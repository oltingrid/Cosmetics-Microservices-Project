import React, { useState } from 'react';
import axios from 'axios';
import './Login.css';

export default function Login() {
  const [email, setEmail] = useState('');
  const [password, setPassword] = useState('');
  const [error, setError] = useState('');

  const handleSubmit = async (e: React.FormEvent) => {
  e.preventDefault();
  try {
    type LoginResponse = { token: string, role: string, magazinId?: number };
    const response = await axios.post<LoginResponse>(
      'http://localhost:8082/auth/login',
      { email, parola: password }
    );
    console.log('Raw login response:', response.data);


    localStorage.setItem('token', response.data.token);
    localStorage.setItem('role', response.data.role);

    if (response.data.magazinId !== undefined) {
      localStorage.setItem('magazinId', response.data.magazinId.toString());
    }

    if (response.data.role === 'ANGAJAT') {
      window.location.href = '/angajat';
    } else if (response.data.role === 'MANAGER') {
      window.location.href = '/manager';
    } else if (response.data.role === 'ADMINISTRATOR') {
      window.location.href = '/administrator';
    } else {
      window.location.href = '/';
    }
    console.log('Login response:', response.data);

  } catch (err) {
    setError('Login failed. Please check credentials.');
  }
};

  return (
    <div className="login-container">
      <h2>Login</h2>
      {error && <p className="error">{error}</p>}
      <form onSubmit={handleSubmit}>
        <input
          type="text"
          placeholder="Email"
          value={email}
          onChange={e => setEmail(e.target.value)}
          required
        />
        <input
          type="password"
          placeholder="Password"
          value={password}
          onChange={e => setPassword(e.target.value)}
          required
        />
        <button type="submit">Login</button>
      </form>
    </div>
  );
}
