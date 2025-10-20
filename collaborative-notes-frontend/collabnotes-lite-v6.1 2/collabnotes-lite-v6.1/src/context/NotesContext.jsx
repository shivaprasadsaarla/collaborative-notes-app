import React, { createContext, useContext, useEffect, useState } from 'react'
import * as api from '../api/mockApi'
import { AuthContext } from './AuthContext'

export const NotesContext = createContext()

export const NotesProvider = ({ children }) => {
  const { currentUser } = useContext(AuthContext)
  const storageKey = `notes_${currentUser || 'guest'}`
  const [notes, setNotes] = useState(() => {
    try { const raw = localStorage.getItem(storageKey); if(raw) return JSON.parse(raw) } catch(e){}
    return []
  })

  useEffect(() => {
    const init = async () => {
      const raw = localStorage.getItem(storageKey)
      if(raw){ setNotes(JSON.parse(raw)); return }
      const server = await api.getNotes()
      setNotes(server)
      localStorage.setItem(storageKey, JSON.stringify(server))
    }
    init()
  }, [currentUser])

  useEffect(() => { try { localStorage.setItem(storageKey, JSON.stringify(notes)) } catch(e){} }, [notes, storageKey])

  const addNote = async (note) => { const n = await api.addNote(note); setNotes(prev=>[n,...prev]); }
  const updateNote = async (id, updates) => { const u = await api.updateNote(id, updates); setNotes(prev => prev.map(p => p.id===id ? u : p)) }
  const deleteNote = async (id) => { await api.deleteNote(id); setNotes(prev => prev.filter(p => p.id!==id)) }
  const togglePin = (id) => setNotes(prev => prev.map(p => p.id===id ? { ...p, pinned: !p.pinned } : p))

  return (<NotesContext.Provider value={{ notes, addNote, updateNote, deleteNote, togglePin }}>{children}</NotesContext.Provider>)
}
