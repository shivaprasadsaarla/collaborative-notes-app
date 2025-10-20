import React, { useContext } from 'react'
import { Routes, Route, Navigate } from 'react-router-dom'
import Login from './pages/Login'
import Home from './pages/Home'
import NoteEditor from './pages/NoteEditor'
import CategoryNotes from './pages/CategoryNotes'
import Categories from './pages/Categories'
import Settings from './pages/Settings'
import Sidebar from './shared/Sidebar'
import Header from './shared/Header'
import { AuthContext } from './context/AuthContext'

export default function App(){
  const { token } = useContext(AuthContext)

  return (
    <div className='app-shell'>
      {token && <Sidebar />}
      <div className='main-area'>
        {token && <Header />}
        <div className='content'>
          <Routes>
            <Route path='/login' element={<Login />} />
            <Route path='/' element={token ? <Home /> : <Navigate to='/login' />} />
            <Route path='/new' element={token ? <NoteEditor /> : <Navigate to='/login' />} />
            <Route path='/edit/:id' element={token ? <NoteEditor /> : <Navigate to='/login' />} />
            <Route path='/categories' element={token ? <Categories /> : <Navigate to='/login' />} />
            <Route path='/categories/:categoryName' element={token ? <CategoryNotes /> : <Navigate to='/login' />} />
            <Route path='/settings' element={token ? <Settings /> : <Navigate to='/login' />} />
            <Route path='*' element={<Navigate to={token ? '/' : '/login'} />} />
          </Routes>
        </div>
      </div>
    </div>
  )
}
