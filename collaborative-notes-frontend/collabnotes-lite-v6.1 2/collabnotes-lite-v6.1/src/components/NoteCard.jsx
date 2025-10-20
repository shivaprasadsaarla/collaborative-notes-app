import React from 'react'
import { Link } from 'react-router-dom'
import { formatDistanceToNow } from 'date-fns'

export default function NoteCard({ note, onTogglePin, onDelete }){
  return (
    <div className='note-card'>
      <div style={{display:'flex',justifyContent:'space-between',alignItems:'start'}}>
        <strong>{note.title}</strong>
        <button className='ghost' onClick={onTogglePin}>{note.pinned ? '📌' : '📍'}</button>
      </div>
      <div style={{marginTop:8,color:'var(--muted)'}}>{note.content}</div>
      <div style={{display:'flex',justifyContent:'space-between',alignItems:'center',marginTop:12}}>
        <div className='note-meta'>{note.category} · {formatDistanceToNow(new Date(note.updatedAt || note.createdAt), { addSuffix: true })}</div>
        <div style={{display:'flex',gap:8}}>
          <Link to={'/edit/'+note.id} className='ghost'>Edit</Link>
          <button className='ghost' onClick={onDelete}>Delete</button>
        </div>
      </div>
      <div style={{marginTop:10}}><Link to={'/categories/'+encodeURIComponent(note.category)} className='note-category'>#{note.category}</Link></div>
    </div>
  )
}
