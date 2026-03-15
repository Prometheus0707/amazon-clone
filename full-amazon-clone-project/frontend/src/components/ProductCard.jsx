function ProductCard({product}){
return(
<div style={{border:'1px solid #ddd',padding:'10px',margin:'10px'}}>
<img src={product.imageUrl} width="200"/>
<h3>{product.name}</h3>
<p>₹{product.price}</p>
<button>Add to Cart</button>
</div>
)
}
export default ProductCard