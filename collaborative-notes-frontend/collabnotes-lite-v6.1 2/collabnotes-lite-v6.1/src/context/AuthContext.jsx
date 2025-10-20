import React, { createContext, useState } from 'react'

export const AuthContext = createContext()

const API_BASE_URL = 'http://localhost:8081/api/auth'

export const AuthProvider = ({ children }) => {
  const [token, setToken] = useState(() => localStorage.getItem('token'))
  const [currentUser, setCurrentUser] = useState(() => localStorage.getItem('currentUser'))
  const [loading, setLoading] = useState(false)
  const [error, setError] = useState(null)

  const login = async (username, password) => {
    setLoading(true)
    setError(null)
    
    try {
      const response = await fetch(`${API_BASE_URL}/login`, {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
        },
        body: JSON.stringify({ 
          username: username, 
          password: password 
        }),
      })

      if (!response.ok) {
        throw new Error('Invalid credentials')
      }

      const data = await response.json()
      const jwtToken = data.token

      // Store JWT token and username
      localStorage.setItem('token', jwtToken)
      localStorage.setItem('currentUser', username)
      setToken(jwtToken)
      setCurrentUser(username)
      setLoading(false)
      
      return { token: jwtToken }
    } catch (err) {
      setLoading(false)
      setError(err.message)
      throw err
    }
  }

  const register = async (username, password) => {
    setLoading(true)
    setError(null)
    
    try {
      const response = await fetch(`${API_BASE_URL}/register`, {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
        },
        body: JSON.stringify({ 
          username: username, 
          password: password 
        }),
      })

      if (!response.ok) {
        throw new Error('Registration failed')
      }

      const data = await response.json()
      setLoading(false)
      
      return data
    } catch (err) {
      setLoading(false)
      setError(err.message)
      throw err
    }
  }

  const logout = () => {
    localStorage.removeItem('token')
    localStorage.removeItem('currentUser')
    setToken(null)
    setCurrentUser(null)
    setError(null)
  }

  return (
    <AuthContext.Provider 
      value={{ 
        token, 
        currentUser, 
        login, 
        register,
        logout, 
        loading, 
        error 
      }}
    >
      {children}
    </AuthContext.Provider>
  )
}