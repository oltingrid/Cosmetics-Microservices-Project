import { useState } from 'react'
import { BrowserRouter, Routes, Route } from 'react-router-dom';
import Login from './view/Login';
import CatalogPage from './view/CatalogPage';
import Logout from './view/Logout';
import reactLogo from './assets/react.svg'
import viteLogo from '/vite.svg'
import './App.css'
import AngajatPage from './view/AngajatPage';
import ManagerPage from './view/ManagerPage';
import AdministratorPage from './view/AdministratorPage';

function App() {
  const [count, setCount] = useState(0)

  return (
    <BrowserRouter>
      <Routes>
        <Route path="/login" element={<Login />} />
        <Route path="/logout" element={<Logout />} />
        <Route path="/" element={<CatalogPage />} />
        <Route path="/angajat" element={<AngajatPage />} />
        <Route path="/manager" element={<ManagerPage />} />
        <Route path="/administrator" element={<AdministratorPage />} />

      </Routes>
    </BrowserRouter>
  )
}

export default App
