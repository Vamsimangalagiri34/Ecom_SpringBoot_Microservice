import '../App.css'

function AuthToggle({ isLogin, onToggle }) {
  return (
    <div className="toggle-group">
      <button
        className={isLogin ? 'active' : ''}
        onClick={() => onToggle(true)}
        type="button"
      >
        Login
      </button>
      <button
        className={!isLogin ? 'active' : ''}
        onClick={() => onToggle(false)}
        type="button"
      >
        Register
      </button>
    </div>
  )
}

export default AuthToggle
