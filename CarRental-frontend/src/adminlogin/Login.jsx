import axios from "axios";
import React, { useState } from "react";
import { useNavigate,Link } from "react-router-dom";

function Login(){
const navigation=useNavigate();
    const[id,setid] =useState("")
    const[password,setpassword] =useState("")
const handleChange=(e)=>{
e.preventDefault()

const data={
    id:id,
    password:password
}
axios.post("http://localhost:8080/admin/login",data)
.then((res)=>{alert(res.data)
  navigation("/home")
})
.catch(e=>alert("something is fishy"))

setid("")
setpassword("")
}



    return(
     
      <div className="border border-danger p-5 mt-3 w-50 container">
          <form action=""  onSubmit={handleChange}>
            <p className=" text-success text-center h1">LogiN</p>
            <input className="form-control mt-3" type="text" placeholder="enter the Admin id" value={id} onChange={(e)=>setid(e.target.value)} required/>
            <input className="form-control mt-3" type="password" placeholder="enter your password"value={password} onChange={(e)=>setpassword(e.target.value)} required/>
            <button className="btn btn-outline-success form-control mt-3">Login</button>

        </form>
        <p className="mt-3">don not have account <Link className="btn btn-outline-info " to={"/register"}>Register</Link></p> 
    
        
      </div>
        
    );
}
export default Login;