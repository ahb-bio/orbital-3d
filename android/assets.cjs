const fs=require('fs'),path=require('path');
let base='https://cdn.jsdelivr.net/npm/three@0.169.0/',mp='https://cdn.jsdelivr.net/npm/@mediapipe/tasks-vision@0.10.14/';
let files={'hand.task':'https://storage.googleapis.com/mediapipe-models/hand_landmarker/hand_landmarker/float16/1/hand_landmarker.task','selfie.tflite':'https://storage.googleapis.com/mediapipe-models/image_segmenter/selfie_segmenter/float16/latest/selfie_segmenter.tflite'};
for(let f of ['build/three.module.js','examples/jsm/loaders/GLTFLoader.js','examples/jsm/loaders/OBJLoader.js','examples/jsm/loaders/STLLoader.js','examples/jsm/utils/BufferGeometryUtils.js','LICENSE'])files['three/'+f]=base+f;
for(let f of ['vision_bundle.mjs','wasm/vision_wasm_internal.js','wasm/vision_wasm_internal.wasm','wasm/vision_wasm_nosimd_internal.js','wasm/vision_wasm_nosimd_internal.wasm'])files['mp/'+f]=mp+f;
files["mp/LICENSE"]="https://www.apache.org/licenses/LICENSE-2.0.txt";
(async()=>{for(let [name,url] of Object.entries(files)){let file='build/assets/'+name;fs.mkdirSync(path.dirname(file),{recursive:true});try{let r=await fetch(url);if(!r.ok)throw Error(r.status);let b=Buffer.from(await r.arrayBuffer());console.log(name,b.length,b.subarray(0,4));fs.writeFileSync(file,b)}catch(e){throw e}}})()
