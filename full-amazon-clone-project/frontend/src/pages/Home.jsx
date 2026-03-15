import {useEffect,useState} from 'react'
import ProductCard from '../components/ProductCard'

function Home(){

const [products,setProducts] = useState([])

useEffect(()=>{
fetch('http://localhost:8080/api/products')
.then(res=>res.json())
.then(data=>setProducts(data))
},[])

return(
<div>
<h1>Store</h1>
{products.map(p=>(
<ProductCard key={p.id} product={p}/>
))}
</div>
)
}

export default Home