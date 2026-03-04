import { useEffect, useState } from "react";
import { AuthContext } from "./AuthContext";
import { authApi } from "../apis/AuthApis/AuthApi";


const AuthProvider = ({ children }) => {

  const [user, setUser] = useState(null);

  useEffect(() => {
    const checkAuth = async () => {
      const res = await authApi();
      if(res){
        setUser(res.data);
      }
    };

    checkAuth();
  }, []);

  return (
    <AuthContext.Provider value={{ user, setUser }}>
      {children}
    </AuthContext.Provider>
  );
};

export default AuthProvider;