export const API_URL = 'http://localhost:8080/api'

export async function getProducts(){
const res = await fetch(API_URL + '/products')
return res.json()
}