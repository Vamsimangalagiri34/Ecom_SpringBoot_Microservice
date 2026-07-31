import { useState } from 'react'
import AuthToggle from '../components/AuthToggle'
import AuthForm from '../components/AuthForm'
import '../App.css'

function AuthPage() {
  const [isLogin, setIsLogin] = useState(true)

  return (
    <div className="auth-shell">
      <div className="auth-container">
        <AuthToggle isLogin={isLogin} onToggle={setIsLogin} />
        <AuthForm isLogin={isLogin} />
      </div>
    </div>
  )
}

export default AuthPage
