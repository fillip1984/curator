import { createFileRoute } from '@tanstack/react-router'
import logo from '../logo.svg'

export const Route = createFileRoute('/')({
  component: App,
})

function App() {
  return (
    <div>
      <button className="bg-primary  px-4 py-2 rounded font-bold text-white">
        Click Me
      </button>
    </div>
  )
}
