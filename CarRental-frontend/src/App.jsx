import React from 'react'
import Adminregister from './Admincomponent/Adminregister'
import 'bootstrap/dist/css/bootstrap.min.css';
import Login from './adminlogin/Login';
import {BrowserRouter,Route,Routes} from "react-router-dom"
import Home from './home/Home';
export default function App() {
  return (
   <BrowserRouter>
  <Routes>
          <Route path="/" element={<Login/>}/>
       <Route path="/register" element={<Adminregister/>}/>
       <Route path="/home" element={<Home/>}/>
  </Routes>
   </BrowserRouter>
    
  );
}
