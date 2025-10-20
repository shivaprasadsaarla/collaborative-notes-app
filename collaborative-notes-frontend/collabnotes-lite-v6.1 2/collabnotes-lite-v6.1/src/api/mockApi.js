// Simulated backend data
let notes = [
  { id: 101, title: 'Welcome to CollabNotes', content: 'This is a sample note. Edit or delete it.', category: 'Personal', pinned: true, createdAt: new Date().toISOString(), updatedAt: new Date().toISOString() },
  { id: 102, title: 'Work tasks', content: 'Finish the API integration.', category: 'Work', pinned: false, createdAt: new Date().toISOString(), updatedAt: new Date().toISOString() }
]

const delay = ms => new Promise(res => setTimeout(res, ms))

export const getNotes = async () => { await delay(200); return [...notes] }
export const getNotesByCategory = async (cat) => { await delay(150); return notes.filter(n => n.category === cat) }
export const addNote = async (note) => { await delay(150); const n = { ...note, id: Date.now(), createdAt: new Date().toISOString(), updatedAt: new Date().toISOString() }; notes.unshift(n); return n }
export const updateNote = async (id, upd) => { await delay(150); notes = notes.map(n => n.id === id ? { ...n, ...upd, updatedAt: new Date().toISOString() } : n); return notes.find(n=>n.id===id) }
export const deleteNote = async (id) => { await delay(120); notes = notes.filter(n=>n.id!==id); return true }
