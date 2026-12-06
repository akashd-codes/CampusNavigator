import React,{createContext,useContext,useEffect,useState}from'react';import api from'./api';
const C=createContext(null);
export function AuthProvider({children}){const[user,setUser]=useState(()=>{try{return JSON.parse(localStorage.getItem('cn_user'))}catch{return null}});
 const login=async(email,password,expectedRole)=>{const{data}=await api.post('/auth/login',{email,password});if(expectedRole&&data.user.role!==expectedRole)throw new Error(`This account is registered as ${data.user.role.toLowerCase()}, not ${expectedRole.toLowerCase()}.`);localStorage.setItem('cn_token',data.token);localStorage.setItem('cn_user',JSON.stringify(data.user));setUser(data.user);};
 const register=async(name,email,password)=>{const{data}=await api.post('/auth/register',{name,email,password});localStorage.setItem('cn_token',data.token);localStorage.setItem('cn_user',JSON.stringify(data.user));setUser(data.user);};
 const logout=()=>{localStorage.removeItem('cn_token');localStorage.removeItem('cn_user');setUser(null)};
 useEffect(()=>{if(localStorage.getItem('cn_token'))api.get('/auth/me').then(({data})=>{setUser(data);localStorage.setItem('cn_user',JSON.stringify(data))}).catch(logout)},[]);
 return <C.Provider value={{user,login,register,logout}}>{children}</C.Provider>}
export const useAuth=()=>useContext(C);
