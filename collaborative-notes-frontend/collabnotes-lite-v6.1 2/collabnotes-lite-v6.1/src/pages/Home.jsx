import React, { useContext, useMemo, useState } from 'react'
import { NotesContext } from '../context/NotesContext'
import NoteCard from '../components/NoteCard'
import { Link } from 'react-router-dom'

export default function Home(){
  const { notes, deleteNote, togglePin } = useContext(NotesContext)
  const [q, setQ] = useState('')

  const filtered = useMemo(()=>{
    const s = q.trim().toLowerCase()
    if(!s) return notes
    return notes.filter(n => (n.title + ' ' + n.content).toLowerCase().includes(s))
  }, [notes, q])

  const pinned = filtered.filter(n => n.pinned)
  const rest = filtered.filter(n => !n.pinned)

  return (
    <div>
      <div className='page-hero'>
        <div>
          <h1>Your Notes</h1>
          <p className='muted'>Search, create, and manage your notes.</p>
        </div>
        <div style={{display:'flex',gap:12,alignItems:'center'}}>
          <input placeholder='Search notes by title or content.' value={q} onChange={e=>setQ(e.target.value)} />
          <Link to='/new'><button className='btn'>New Note</button></Link>
        </div>
      </div>

      {pinned.length>0 && (
        <section>
          <h3>Pinned</h3>
          <div className='notes-grid'>{pinned.map(n=> <NoteCard key={n.id} note={n} onTogglePin={()=>togglePin(n.id)} onDelete={()=>deleteNote(n.id)} />)}</div>
        </section>
      )}

      <section style={{marginTop:16}}>
        <h3>All Notes</h3>
        <div className='notes-grid'>{rest.map(n=> <NoteCard key={n.id} note={n} onTogglePin={()=>togglePin(n.id)} onDelete={()=>deleteNote(n.id)} />)}</div>
      </section>
    </div>
  )
}
