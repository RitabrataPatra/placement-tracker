import React from 'react'
import Navbar from './Navbar'

import { Outlet } from "react-router-dom"
import Container from '@mui/material/Container'
const Layout = () => {
  return (
    <>
    <Navbar/>
    <Container maxWidth = "xl">
      <Outlet />
      </Container>
      </>
  )
}

export default Layout