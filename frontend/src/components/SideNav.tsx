import { Link } from '@tanstack/react-router'
import { BsGrid3X3Gap } from 'react-icons/bs'
import { RiTeamLine } from 'react-icons/ri'
import { PiHandshakeDuotone, PiSignOutLight } from 'react-icons/pi'
import { MdOutlineLightMode } from 'react-icons/md'

export default function SideNav() {
  const menuItems = [
    { label: 'Applications', icon: <BsGrid3X3Gap />, href: '/' },
    { label: 'Teams', icon: <RiTeamLine />, href: '/teams' },
    { label: 'Vendors', icon: <PiHandshakeDuotone />, href: '/vendors' },
  ]

  const trailingMenuItems = [
    { icon: <PiSignOutLight />, label: 'Log out', onClick: () => {} },
    { icon: <MdOutlineLightMode />, label: 'UI Mode', onClick: () => {} },
  ]

  return (
    <nav className="border-r min-w-[100px] p-2 flex flex-col">
      {/* branding */}
      <div className="text-center mb-8">
        <h3>Curator</h3>
      </div>

      {/* main menu */}
      <div className="flex flex-col gap-2 flex-1">
        {menuItems.map((item) => (
          <Link
            key={item.label}
            to={item.href}
            className="flex items-center gap-2 px-4 py-2 hover:bg-primary/80 [&.active]:bg-primary rounded-lg font-bold"
          >
            {item.icon}
            {item.label}
          </Link>
        ))}
      </div>

      {/* trailing menu */}
      <div className="flex flex-col gap-2">
        {trailingMenuItems.map((item) => (
          <button
            key={item.label}
            type="button"
            onClick={item.onClick}
            className="flex items-center gap-2 px-4 py-2"
          >
            {item.icon}
            {item.label}
          </button>
        ))}
      </div>
    </nav>
  )
}
