import React from 'react';
import { useCart } from '../context/CartContext';

const ProductCard = ({ product, onEdit, onDelete }) => {
  const { addToCart } = useCart();

  const handleAddToCart = () => {
    addToCart(product);
    alert(`${product.name} added to cart!`);
  };

  return (
    <div className="product-card">
      <img 
        src={product.imageUrl || '/placeholder-image.jpg'} 
        alt={product.name}
        className="product-image"
      />
      <div className="product-info">
        <h3 className="product-name">{product.name}</h3>
        <p className="product-description">{product.description}</p>
        <p className="product-price">${product.price}</p>
        <p className="product-stock">In Stock: {product.stockQuantity}</p>
        <p className="product-category">Category: {product.category}</p>
        
        <div className="product-actions">
          <button 
            onClick={handleAddToCart}
            className="btn-add-to-cart"
            disabled={product.stockQuantity === 0}
          >
            {product.stockQuantity === 0 ? 'Out of Stock' : 'Add to Cart'}
          </button>
          
          {/* Admin actions - you might want to hide these for regular users */}
          <button 
            onClick={() => onEdit(product)}
            className="btn-edit"
          >
            Edit
          </button>
          <button 
            onClick={() => onDelete(product.id)}
            className="btn-delete"
          >
            Delete
          </button>
        </div>
      </div>
    </div>
  );
};

export default ProductCard;