import { useState } from "react";
import reactLogo from './assets/react.svg';
import viteLogo from '/vite.svg';

function App() {
  const [count, setCount] = useState(0);  // Definindo o estado de count

  // Função para incrementar o valor de count
  const incrementCount = () => setCount(count + 1);

  return (
    <>
      <div>
        <a href="https://vitejs.dev" target="_blank" rel="noopener noreferrer">
          <img src={viteLogo} className="logo" alt="Vite logo" />
        </a>
        <a href="https://react.dev" target="_blank" rel="noopener noreferrer">
          <img src={reactLogo} className="logo react" alt="React logo" />
        </a>
      </div>

      {/* Exibindo o valor de count */}
      <div>
        <p>Contagem: {count}</p>
        <button onClick={incrementCount}>Incrementar Contagem</button>
      </div>
    </>
  );
}

export default App;
