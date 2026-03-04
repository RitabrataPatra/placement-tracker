import { useEffect, useState } from 'react'
import { HashRouter, Routes, Route, Navigate, BrowserRouter } from 'react-router-dom';
import reactLogo from './assets/react.svg'
import viteLogo from '/vite.svg'
import './App.css'
  import Button from '@mui/material/Button';
import Login from '../components/AuthComponents/Login';
import HomePageComponent from '../components/UserComponents/HomePageComponent';
import Navbar from '../components/Navbar';
import Container from '@mui/material/Container';
import Layout from '../components/Layout';
import { authApi } from '../apis/AuthApis/AuthApi';
import AuthProvider from '../context/AuthProvider';


function App() {

  return (
    <>
    <AuthProvider>
     <BrowserRouter>
      <Routes>

        {/* Login page WITHOUT navbar */}
        <Route path="/login" element={<Login />} />
        
        {/* All pages WITH navbar */}
        <Route element={<Layout />}>

          <Route path="/" element={<HomePageComponent />} />

        </Route>

      </Routes>
    </BrowserRouter>
    </AuthProvider>
    </>
  )
}

export default App
