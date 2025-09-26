import Header from './components/header/Header';
import Card from './components/card/Card';
import '@fontsource/poppins/700.css';
import './App.css';

function App() {
  return (
    <div className="App" >
     <h1 style={{ fontFamily: 'Poppins, sans-serif',color:'#032859' }}>TODO LIST</h1>
     <Header/>  
     <Card/>
    </div>
    
  );
}

export default App;
