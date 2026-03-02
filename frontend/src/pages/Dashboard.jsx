import { useEffect } from "react";

function Dashboard(){

  const [report, setReport] = useState("");

  const generateReport = async () => {
    try {
      const response = await api.post("/accounts/ai/report", {
        balance,
        transactionCount
      });

      setReport(response.data);

    } catch (error) {
      alert("Failed to generate report");
    }
  };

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
      <button onClick={generateReport}>
        Generate AI Report
      </button>

      {report && (
        <div>
          <h3>AI Report:</h3>
          <pre>{report}</pre>
        </div>
      )}
    </div>
  )
}

export default Dashboard;