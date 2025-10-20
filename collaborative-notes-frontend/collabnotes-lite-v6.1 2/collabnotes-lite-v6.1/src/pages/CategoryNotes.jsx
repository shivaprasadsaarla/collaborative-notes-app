import React, { useContext, useMemo } from 'react'
import { useParams } from 'react-router-dom'
import { NotesContext } from '../context/NotesContext'
import NoteCard from '../components/NoteCard'

export default function CategoryNotes(){
  const { categoryName } = useParams()
  const { notes, deleteNote, togglePin } = useContext(NotesContext)

  const filtered = useMemo(() => notes.filter(n => n.category === categoryName), [notes, categoryName])

  return (
    <div>
      <h2>Category: {categoryName}</h2>
      <div className='notes-grid' style={{marginTop:12}}>
        {filtered.length === 0 && <div className='muted'>No notes in this category.</div>}
        {filtered.map(n => <NoteCard key={n.id} note={n} onDelete={() => deleteNote(n.id)} onTogglePin={() => togglePin(n.id)} />)}
      </div>
    </div>
  )
}
