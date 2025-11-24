import React, {useState} from 'react';
import api from '../api/api';
import {useNavigate} from 'react-router-dom';

export default function Login(){
  const [email,setEmail] = useState('admin@librario.com');
  const [password,setPassword] = useState('admin123');
  const [msg,setMsg] = useState('');
  const nav = useNavigate();

  const submit = async (e) => {
    e.preventDefault();
    try{
      const res = await api.post('/auth/login',{ email, password });
      localStorage.setItem('token', res.data.token);
      setMsg('Logged in');
      nav('/');
    }catch(err){
      setMsg(err.response?.data || 'Error');
    }
  };

  return (<div style={{maxWidth:420}}>
    <h2>Login</h2>
    <form onSubmit={submit}>
      <label>Email</label>
      <input value={email} onChange={e=>setEmail(e.target.value)} />
      <label>Password</label>
      <input type="password" value={password} onChange={e=>setPassword(e.target.value)} />
      <button type="submit">Login</button>
    </form>
    <div>{msg}</div>
  </div>);
}
