// Guarda o jogo no aparelho para abrir sem internet. Ao mudar a lista de arquivos, aumente a versão.
const CACHE='pintar-v8';
const FILES=['./','desenhos.js','fotos/hd/indice.js','fotos/q45/indice.js','app.webmanifest','fontes/jost-400.woff2','fontes/jost-500.woff2','fontes/jost-600.woff2','fontes/pixelify-700.woff2','icones/icone-180.png','icones/icone-192.png','icones/icone-512.png'];
self.addEventListener('install',e=>e.waitUntil(caches.open(CACHE).then(c=>c.addAll(FILES.map(f=>new Request(f,{cache:'reload'})))).then(()=>self.skipWaiting())));
self.addEventListener('activate',e=>e.waitUntil(caches.keys().then(ks=>Promise.all(ks.filter(k=>k.startsWith('pintar-')&&k!==CACHE).map(k=>caches.delete(k)))).then(()=>self.clients.claim())));
// Com internet, busca a versão nova; sem internet (ou se demorar mais de 3 s), usa a guardada.
self.addEventListener('fetch',e=>{
 const u=new URL(e.request.url);if(e.request.method!=='GET'||u.origin!==location.origin)return;
 e.respondWith((async()=>{
  const c=await caches.open(CACHE),old=await c.match(e.request.mode==='navigate'?'./':e.request);
  if(old&&u.pathname.endsWith('.json'))return old; // as fotos não mudam dentro da mesma versão
  const net=fetch(u.href,{cache:'no-cache'}).then(r=>{if(r.ok)c.put(e.request.mode==='navigate'?'./':e.request,r.clone());return r});
  if(!old)return net;
  return Promise.race([net.then(r=>r.ok?r:old,()=>old),new Promise(r=>setTimeout(r,3000,old))]);
 })());
});
