import {render,screen} from "@testing-library/react";
import '@testing-library/jest-dom/vitest'
import { describe, expect, it } from 'vitest'
import App from './App'

describe('App', ()=> {
    it('renders CinePulse heading', () => {
        render(<App />)
        expect(screen.getByRole('heading', { name: /CinePulse/i })).toBeInTheDocument()
    })
})
