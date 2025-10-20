import React, { useContext, useEffect, useState } from 'react'
import { useNavigate, useParams } from 'react-router-dom'
import { NotesContext } from '../context/NotesContext'

const CATS = ['Work','Personal','Idea','Other']

export default function NoteEditor(){
  const { id } = useParams()
  const navigate = useNavigate()
  const { notes, addNote, updateNote } = useContext(NotesContext)
  const editing = Boolean(id)
  const existing = notes.find(n=>String(n.id)===String(id))

  const [title, setTitle] = useState(editing ? existing?.title : '')
  const [content, setContent] = useState(editing ? existing?.content : '')
  const [category, setCategory] = useState(editing ? existing?.category : 'Personal')

  useEffect(()=>{ if(editing && !existing) navigate('/') },[editing, existing])

  const save = async ()=>{
    const payload = { title, content, category }
    if(editing) await updateNote(existing.id, payload)
    else await addNote(payload)
    navigate('/')
  }

  return (
    <div style={{maxWidth:800}}>
      <div style={{display:'flex',gap:8,marginBottom:12}}>
        <button className='ghost' onClick={()=>navigate('/')}>Cancel</button>
        <button className='btn' onClick={save}>Save Note</button>
      </div>
      <div className='card editor'>
        <input className='title' value={title} onChange={e=>setTitle(e.target.value)} placeholder='Your note title' />
        <div style={{marginTop:8}}>
          <label>Category</label>
          <select value={category} onChange={e=>setCategory(e.target.value)} style={{marginTop:6}}>{CATS.map(c=> <option key={c} value={c}>{c}</option>)}</select>
        </div>
        <div style={{marginTop:12}}>
          <label>Content</label>
          <textarea value={content} onChange={e=>setContent(e.target.value)} rows={10} style={{width:'100%',marginTop:6}}></textarea>
        </div>
      </div>
    </div>
  )
}
