import React, { createContext, useEffect, useState } from 'react'

export const ThemeContext = createContext()

export const ThemeProvider = ({ children }) => {
  const [theme, setThemeState] = useState(() => localStorage.getItem('theme') || 'light')

  useEffect(() => {
    document.documentElement.setAttribute('data-theme', theme)
    localStorage.setItem('theme', theme)
  }, [theme])

  // Keep toggleTheme for legacy use (like keyboard shortcuts)
  const toggleTheme = () =>
    setThemeState(t => (t === 'light' ? 'dark' : 'light'))

  // Add direct setter for UI buttons
  const setTheme = (value) => setThemeState(value)

  return (
    <ThemeContext.Provider value={{ theme, setTheme, toggleTheme }}>
      {children}
    </ThemeContext.Provider>
  )
}
