import React, { useContext, useState } from 'react'
import { useNavigate } from 'react-router-dom'
import { AuthContext } from '../context/AuthContext'

export default function Login() {
  const { login, demoUsers = [] } = useContext(AuthContext) || {}
  const [username, setUsername] = useState('')
  const [password, setPassword] = useState('')
  const [error, setError] = useState(null)
  const nav = useNavigate()

  const submit = async (e) => {
    e.preventDefault()
    setError(null)

    if (!username || !password) {
      setError("Username and password are required.")
      return
    }

    try {
      await login(username, password)
      nav('/')
    } catch (err) {
      setError(err?.message || "Login failed. Please try again.")
    }
  }

  return (
    <div className='login-wrap'>
      <form className='login-card' onSubmit={submit}>
        <h2>CollabNotes</h2>
        <p className='muted'>Sign in to continue</p>

        <label>Username</label>
        <input
          value={username}
          onChange={e => setUsername(e.target.value)}
          placeholder='user'
          autoComplete='username'
        />

        <label>Password</label>
        <input
          type='password'
          value={password}
          onChange={e => setPassword(e.target.value)}
          placeholder='pass'
          autoComplete='current-password'
        />

        {error && <div className='error'>{error}</div>}

        <div className='login-actions'>
          <div className='muted small'>
            Demo: {demoUsers.map(u => u.username).join(' • ')}
          </div>
          <button className='btn' type='submit'>Login</button>
        </div>
      </form>
    </div>
  )
}
