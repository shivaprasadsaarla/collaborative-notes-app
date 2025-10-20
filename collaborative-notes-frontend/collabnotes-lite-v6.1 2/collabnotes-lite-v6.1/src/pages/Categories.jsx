import React, { useContext, useMemo, useEffect, useState } from 'react'
import { NotesContext } from '../context/NotesContext'
import { Link } from 'react-router-dom'

export default function Categories(){
  const { notes } = useContext(NotesContext)
  const [categories, setCategories] = useState([])

  useEffect(() => {
    fetch('/api/categories')
      .then(res => res.json())
      .then(data => setCategories(data))
      .catch(err => console.error('Failed to fetch categories', err))
  }, [])

  const counts = useMemo(() => {
    const m = {}
    notes.forEach(n => {
      const c = n.category || 'Other'
      m[c] = (m[c] || 0) + 1
    })
    return m
  }, [notes])

  return (
    <div>
      <h2>Categories</h2>
      <p>Click a category to view notes in that category.</p>
      {categories.map(c => (
        <div key={c.name}>
          <Link to={`/category/${c.name}`}>
            📁 {c.name} ({counts[c.name] || 0})
          </Link>
        </div>
      ))}
    </div>
  )
}
