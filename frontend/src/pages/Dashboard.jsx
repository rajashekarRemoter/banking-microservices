import { useEffect } from "react";

function Dashboard(){

  useEffect(()=>{
    const token = localStorage.getItem("token");

    if(!token){
      window.location = "/";
    }
  },[]);

  return(
    <div>
      <h2>Dashboard</h2>
      <p>Login successful 🎉</p>
    </div>
  )
}

export default Dashboard;