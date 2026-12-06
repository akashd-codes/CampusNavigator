import React,{useEffect,useMemo,useRef,useState}from'react';
export default function FloorMap({floor,floors=[],nodes=[],path=[],startId,endId,playing=true,onFloorChange}){const[progress,setProgress]=useState(0);
 const progressRef=useRef(0);
 const levelByFloorId=useMemo(()=>Object.fromEntries(floors.map(f=>[f.id,f.level])),[floors]);
 const positionedNodes=useMemo(()=>nodes.map(n=>{
   if(n.type==='LIFT')return {...n,x:850,y:320};
   if(n.type==='STAIRS')return {...n,x:850,y:500};
   const floorNodes=nodes.filter(node=>node.floorId===n.floorId&&!['LIFT','STAIRS','WAYPOINT'].includes(node.type));
   const index=floorNodes.findIndex(node=>node.id===n.id);
   const level=levelByFloorId[n.floorId];
   let x=n.x,y=n.y;
   if(level===-1){x=180+index*300;y=250;}
   if(level===0){x=160+(index%3)*260;y=170+(index/3)*210;}
   if(level===1){x=100+(index%2)*650;y=160+(index/2)*250;}
   if(level===2){x=160+(index%4)*230;y=160+(index/4)*300;}
   return {...n,x,y};
 }),[nodes,levelByFloorId]);
 const positionById=useMemo(()=>Object.fromEntries(positionedNodes.map(n=>[n.id,n])),[positionedNodes]);
 const displayPath=useMemo(()=>path.map(n=>positionById[n.id]||n),[path,positionById]);
 useEffect(()=>{progressRef.current=0;setProgress(0)},[path.map(n=>n.id).join(',')]);
 useEffect(()=>{if(!playing||displayPath.length<2)return;let raf;let last=0;let position=progressRef.current;const tick=t=>{if(!last)last=t;const delta=t-last;last=t;position=Math.min(displayPath.length-1,position+delta/5000);progressRef.current=position;setProgress(position);if(position<displayPath.length-1)raf=requestAnimationFrame(tick)};raf=requestAnimationFrame(tick);return()=>cancelAnimationFrame(raf)},[displayPath.map(n=>n.id).join(','),playing]);
 const current=displayPath.length?(()=>{const i=Math.min(Math.floor(progress),displayPath.length-2);const f=progress-i;const a=displayPath[i],b=displayPath[Math.min(i+1,displayPath.length-1)];return{x:a.x+(b.x-a.x)*f,y:a.y+(b.y-a.y)*f,angle:Math.atan2(b.y-a.y,b.x-a.x)*180/Math.PI+90}})():null;
 useEffect(()=>{if(playing&&path.length&&onFloorChange){const idx=Math.min(Math.floor(progress),path.length-1);onFloorChange(path[idx].floorId)}},[playing,progress,path,onFloorChange]);
 const visiblePath=displayPath.filter(n=>n.floorId===floor?.id);return <div className="map-wrap"><div className="map-meta"><span>{floor?.name||'Floor map'}</span><small>Illustrative layout · editable coordinates</small></div><svg viewBox="0 0 1000 650" role="img" aria-label={`${floor?.name||'Floor'} interactive map`}>
 <rect x="15" y="15" width="970" height="620" rx="20" fill="#f7faff" stroke="#d7e2ee"/>
 <path d="M35 300 H965 M310 35 V615 M650 35 V615" stroke="#dce6f1" strokeWidth="82" strokeLinecap="round" fill="none"/>
 <path d="M35 300 H965 M310 35 V615 M650 35 V615" stroke="#fff" strokeWidth="66" strokeLinecap="round" fill="none"/>
 {positionedNodes.filter(n=>n.floorId===floor?.id&&n.type!=='LIFT'&&n.type!=='STAIRS'&&n.type!=='WAYPOINT').map(n=>{
   const label=n.name?.length>18?n.name.slice(0,18)+'…':n.name;
   return <g key={`room-${n.id}`}><rect x={n.x-85} y={n.y-42} width="170" height="84" rx="9" fill="#e8f0f8" stroke="#b9cadb"/><text x={n.x} y={n.y+5} textAnchor="middle" fill="#60758b" fontSize="15">{label}</text></g>
 })}
 <rect x="790" y="235" width="125" height="90" rx="10" fill="#e1f2ff" stroke="#7bb9e8"/><text x="852" y="285" textAnchor="middle" fill="#17689f" fontSize="16">Lift</text>
 <rect x="790" y="430" width="125" height="90" rx="10" fill="#fff0db" stroke="#e6b76e"/><text x="852" y="480" textAnchor="middle" fill="#9a641b" fontSize="16">Stairs</text>
 {visiblePath.length>1&&<polyline points={visiblePath.map(n=>`${n.x},${n.y}`).join(' ')} fill="none" stroke="#1676d2" strokeWidth="8" strokeLinecap="round" strokeLinejoin="round" strokeDasharray="12 8"/>}
 {positionedNodes.filter(n=>n.floorId===floor?.id).map(n=><g key={n.id}><circle cx={n.x} cy={n.y} r="7" fill="#7892aa" stroke="white" strokeWidth="3"/><text x={n.x+10} y={n.y-12} fontSize="12" fill="#41566d">{n.name}</text></g>)}
 {visiblePath.map((n,i)=><g key={`p${n.id}`}><circle cx={n.x} cy={n.y} r="10" fill={n.id===startId?'#20a36b':n.id===endId?'#e34f5f':'#1676d2'} stroke="white" strokeWidth="3"/></g>)}
 {current&&displayPath[Math.floor(progress)]?.floorId===floor?.id&&<g transform={`translate(${current.x},${current.y})`}><ellipse cx="0" cy="13" rx="11" ry="4" fill="#102b4e" opacity=".16"/><g className={`walker-gait${playing?' is-walking':''}`} transform={`rotate(${current.angle})`} stroke="#fff" strokeWidth="1.5" strokeLinecap="round" strokeLinejoin="round"><g className="walker-leg walker-leg-left"><path d="M-2 5 -5 12" fill="none" stroke="#173b61" strokeWidth="4"/><path d="M-5 12h-3" fill="none" stroke="#173b61" strokeWidth="3"/></g><g className="walker-leg walker-leg-right"><path d="M2 5 5 12" fill="none" stroke="#173b61" strokeWidth="4"/><path d="M5 12h3" fill="none" stroke="#173b61" strokeWidth="3"/></g><g className="walker-arm walker-arm-left"><path d="M-5-1 -9 4" fill="none" stroke="#f0b887" strokeWidth="3.5"/></g><g className="walker-arm walker-arm-right"><path d="M5-1 9 4" fill="none" stroke="#f0b887" strokeWidth="3.5"/></g><g className="walker-body"><rect x="-5.5" y="-3" width="11" height="11" rx="4" fill="#287bc1"/><circle cy="-9" r="5.5" fill="#f3c7a2"/><path d="M-5.5-9 Q-5.5-15 0-15 Q5-15 5.5-9 L3-11 Q0-9-3-11Z" fill="#26384a"/><circle cx="-2" cy="-8.5" r=".7" fill="#26384a" stroke="none"/><circle cx="2" cy="-8.5" r=".7" fill="#26384a" stroke="none"/></g></g></g>}
 </svg><div className="map-legend"><span><i className="dot start"/>Start</span><span><i className="dot end"/>Destination</span><span><i className="dot route"/>Route</span><span><i className="dot node"/>Node</span></div></div>}
