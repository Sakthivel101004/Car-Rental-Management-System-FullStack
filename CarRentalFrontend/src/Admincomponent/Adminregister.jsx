import React, { useState } from "react";
import axios from "axios";
import { Link, useNavigate } from "react-router-dom";
function Adminregister(){
    const[id,setid]=useState("")
     const[role,setrole]=useState("")
      const[password,setpassword]=useState("")
     const nav=useNavigate();
     
const registerhandling=(e)=>{
     e.preventDefault()
    const register={
        id:id,
        role:role,
        password:password

    }
   axios.post("http://localhost:8080/admin/reg",register)
.then((response)=> {
    console.log(response.data)
    nav("/")
    
    alert(response.data)
})
.catch((e)=>{console.log(e)
    alert("warning!!!")
})

}
    return(
       <div className="container mt-3 border border-success border-2 p-4 w-50">
        <form onSubmit={registerhandling}>
            <p className="text-center h1 text-success ">Admin Register Form</p>
            <input className="form-control mb-2 " type="text" placeholder="enter your id" onChange={(e)=>setid(e.target.value)}  required/>
            <input className="form-control mb-2 " type="text" placeholder="enter your role"onChange={(e)=>setrole(e.target.value)} required/>
            <input className="form-control mb-2 "  type="text" placeholder="enter your password" onChange={(e)=>setpassword(e.target.value)} required/>
            <button className="form-control btn btn-outline-success" type="submit">Register</button>
        </form>
        <p className="mt-3">you already have a account   <Link className="btn btn-outline-info " to="/">Sign In</Link></p>
       </div>
    );
}
export default Adminregister;