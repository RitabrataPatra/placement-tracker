import React, { useState } from 'react'
import Stack from '@mui/material/Stack';
import TextField from '@mui/material/TextField';
import Button from '@mui/material/Button';
import Link from '@mui/material/Link';
import { FaGithub } from "react-icons/fa";
import CircularProgress from '@mui/material/CircularProgress';
const Login = () => {
    const [loading , setLoading] = useState(false);
    const handleGithubAuthLink = () => {
       setLoading(true);

    setTimeout(() => {
    window.location.href = "http://localhost:8080/oauth2/authorization/github";
    }, 800);
    }
    return (
        <div className='h-screen flex items-center justify-center'>

            <Button onClick={handleGithubAuthLink}
                disabled={loading} variant='contained'>
                    {loading ? <><p className='text-white'>Please wait</p> <CircularProgress size={20} /></>: (
                        <Stack direction="row" spacing={1.5} alignItems="center">
                    <FaGithub size={20} />
                    <p>Login with Github</p>
                </Stack>
                    )}
                
            </Button>

        </div>
    )
}

export default Login