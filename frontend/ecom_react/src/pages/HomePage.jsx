import { useEffect, useState } from 'react'
import ProductCard from '../components/ProductCard'
import sampleProducts from '../data/sampleProducts'
import '../App.css'

function HomePage() {
  const [products, setProducts] = useState(sampleProducts)
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState('')

  useEffect(() => {
    const loadProducts = async () => {
      try {
        const response = await fetch('/api/products')
        if (!response.ok) throw new Error('Failed to load products')
        const data = await response.json()
        setProducts(data)
      } catch (err) {
        setError(err.message)
        setProducts(sampleProducts)
      } finally {
        setLoading(false)
      }
    }

    loadProducts()
  }, [])

  return (
    <div className="home-shell">
      <header className="hero-section">
        <div className="hero-copy">
          <p className="eyebrow">New season • Fresh arrivals</p>
          <h1>Shop premium products with a polished modern experience.</h1>
          <p className="hero-text">
            Discover curated essentials across electronics, fashion, home, beauty, and sports.
          </p>
          <div className="hero-actions">
            <a href="#products" className="primary-btn">
              Explore products
            </a>
            <a href="#auth" className="secondary-btn">
              Join the store
            </a>
          </div>
        </div>

        <div className="hero-panel">
          <div className="panel-card">
            <h3>Why shoppers love us</h3>
            <ul>
              <li>Fast checkout experience</li>
              <li>Trusted quality products</li>
              <li>Secure authentication flow</li>
            </ul>
          </div>
        </div>
      </header>

      <section id="products" className="products-section">
        <div className="section-heading">
          <div>
            <p className="eyebrow">Featured collection</p>
            <h2>Best sellers right now</h2>
          </div>
          <span className="pill">{products.length} items</span>
        </div>

        {loading && <p className="status">Loading products...</p>}
        {error && <p className="status error">{error}</p>}

        {!loading && !error && (
          <div className="product-grid">
            {products.map((product) => (
              <ProductCard key={product.productId} product={product} />
            ))}
          </div>
        )}
      </section>
    </div>
  )
}

export default HomePage
