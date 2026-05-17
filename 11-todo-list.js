let arr=[];
function ready(){
        
        let j=0;
        let kia='';
        while(j<(arr.length)){
            let ele=`<p><div class="result">${arr[j].name} </div><div class="result1">${arr[j].dates}</div><button onclick="arr.splice(${j},1);ready();"class="delete">Delete</button></p>`
            kia=kia+ele;
            j++;
        }
         document.querySelector('.dis').innerHTML=`${kia} `;

        document.querySelector('.box').value='';
        document.querySelector('.box1').value='';
    }
    

function add(){
    const name=document.querySelector('.box').value;
    const dates=document.querySelector('.box1').value;
    
    
     arr.push({name,dates})
    let i=0;
    let kio='';
    while(i<(arr.length)){
        let oname=arr[i].name;
        let odate=arr[i].dates;
        let html=`<p> <div class="result">${oname}</div><div class="result1">${odate}</div><button onclick="arr.splice(${i},1);ready();"class="delete">Delete</button></p>`;
        kio=kio+html;
        i++;
    }
    
    
    
   
    document.querySelector('.dis').innerHTML=`${kio} `;

    document.querySelector('.box').value='';
    document.querySelector('.box1').value='';
    
}
