import axios from "axios"
// import { useNavigate } from "react-router-dom"

export const authApi = async () => {
  try {
    const response = await axios.get(
      "http://localhost:8080/api/auth/me",
      { withCredentials: true }
    );

    return response;

  } catch (error) {
    console.log("error during github auth" , error)
    if (error.response?.status === 401) {
    //   window.location.href = "/login";
    }
  }
};

export const logOutApi = async () =>{
    try {
        await axios.get("http://localhost:8080/logout",  { withCredentials: true })
    
    } catch (error) {
        console.log("Error while logging out" , error)
    }
    finally{
        window.location.href = "/login" 
    }
   
}