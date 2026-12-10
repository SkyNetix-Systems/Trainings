
document.addEventListener('click', async (event) => {
 const button = event.target.closest('[data-run]');
 if (!button) return;
 const example = button.closest('.example');
 const code = example.querySelector('pre code').textContent;
 const output = example.querySelector('.output');
 output.textContent = 'Running…';
 const escaped = code.replace(/<\/script/gi, '<\\/script');
 const html = `<!doctype html><html><body><script>
 const lines=[];
 const oldLog=console.log, oldError=console.error, oldTable=console.table;
 function show(kind,args){lines.push(kind+': '+args.map(v=>{try{return typeof v==='object'?JSON.stringify(v):String(v)}catch{return String(v)}}).join(' '));}
 console.log=(...a)=>show('LOG',a); console.error=(...a)=>show('ERROR',a); console.table=(...a)=>show('TABLE',a);
 window.onerror=(m)=>show('ERROR',[m]);
 try { ${escaped} } catch(e) { show('ERROR',[e.message]); }
 setTimeout(()=>parent.postMessage({type:'skynetix-output',id:${JSON.stringify(button.dataset.run)},text:lines.join('\\n')||'Code executed. No console output.'},'*'),50);
 <\/script></body></html>`;
 const frame=document.createElement('iframe');
 frame.hidden=true; frame.srcdoc=html; frame.dataset.run=button.dataset.run;
 document.body.append(frame);
 window.addEventListener('message', function handler(e){
   if(e.data?.type==='skynetix-output' && e.data.id===button.dataset.run){
     output.textContent=e.data.text; frame.remove(); window.removeEventListener('message',handler);
   }
 });
});
