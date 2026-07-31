function ProductCard({ product }) {
  const price = new Intl.NumberFormat('en-US', {
    style: 'currency',
    currency: 'USD',
  }).format(Number(product.price) || 0)

  const stars = Array.from({ length: 5 }, (_, index) => index < Math.round(product.rating || 0))

  return (
    <article className="product-card">
      <img src={product.imageUrl} alt={product.name} className="product-image" />

      <div className="product-content">
        <div className="product-meta">
          <span className="product-category">{product.categoryName}</span>
          <span className="product-stock">{product.stockQuantity} in stock</span>
        </div>

        <h3>{product.name}</h3>
        <p>{product.description}</p>

        <div className="product-rating">
          <span>
            {stars.map((filled, index) => (
              <span key={`${product.productId}-${index}`} className={filled ? 'star filled' : 'star'}>
                ★
              </span>
            ))}
          </span>
          <span className="rating-count">({product.reviewCount || 0})</span>
        </div>

        <div className="product-footer">
          <strong>{price}</strong>
          <button type="button" className="card-btn">
            Add to cart
          </button>
        </div>
      </div>
    </article>
  )
}

export default ProductCard
