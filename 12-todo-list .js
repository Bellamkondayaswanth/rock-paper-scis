let arr=[];
function ready(){
        
        let j=0;
        let kia='';
        while(j<(arr.length)){
            let ele=`<p><div>${arr[j].name} ${arr[j].dates}<button onclick="arr.splice(${j},1);ready();"class="delete">Delete</button></p>`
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
    
     let kio='';
     arr.push({name,dates})
    arr.forEach(function(value,index){
        kio=<p><div>${value.name}</div><div>${value.dates}</div><button onclick="arr.splice(index,1);ready():">Delete</button></p>
        sum=sum+kio
    })
    
    
    
   
    document.querySelector('.dis').innerHTML=`${sum} `;

    document.querySelector('.box').value='';
    document.querySelector('.box1').value='';
    
}
