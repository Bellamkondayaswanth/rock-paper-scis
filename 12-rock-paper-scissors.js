 
function ransom(){
    document.querySelector('.')
}
        
        const score=JSON.parse(localStorage.getItem('scre'))||{wins:0,
            loses:0,
            tie:0
        };
        let id;
        let Isplay=false;
        function Autoplay(){
            if(!Isplay){
                document.querySelector('.auto').innerHTML=`Stop play`;
                id=setInterval(function(){
                    const xxx=player();
                    playgame(xxx);

                },2000);
                Isplay=true;

                
            }
            else{
                clearInterval(id);
                Isplay=false;
                 document.querySelector('.auto').innerHTML=`Auto play`;

            }
        }
                let variable2;
                let numberl;
                function player(){
                        numberl=Math.random();
                
                        if(numberl<=(1/3)){
                            
                            
                        
                            variable2='rock';
                        }
                        else if(numberl<=(2/3)){
                            
                            
                            variable2='paper';
                            
                        }
                        else{
                            
                            
                        variable2='scissors';

                            
                        }
                        return variable2;
                }
        
            let computerMove;
            let number;
            let result;
            
            function playgame(variable){
                

                
                    number=Math.random();
                    if(variable==='rock'){
                        if(number<=(1/3)){
                            console.log('computer picked rock');
                            console.log('tie');
                            
                            result='tie';
                            computerMove='rock';
                        }
                        else if(number<=(2/3)){
                            console.log('computer picked paper');
                            console.log('you lost');
                            
                            computerMove='paper';
                            result='lose';
                        }
                        else{
                            console.log('computer picked scissors');
                            console.log('you won');
                            
                        computerMove='scissors';

                            result='won';
                        }
                    }
                    else if(variable==='paper'){
                        if(number<=(1/3)){
                            console.log('computer picked rock');
                            console.log('you won');
                            
                            computerMove='rock';
                            result='won';
                        }
                        else if(number<=(2/3)){
                            console.log('computer picked paper');
                            console.log('tie');
                        
                            computerMove='paper';
                            result='tie';
                            
                        }
                        else{
                            console.log('computer picked scissors');
                            console.log('you lost');
                        
                            computerMove='scissors';

                            result='lose';
                    
                            
                            
                        }
                    }
                    else{     
                        if(number<=(1/3)){
                            console.log('computer picked rock');
                            console.log('you lost');
                        
                            computerMove='rock';
                            result='lose';
                        }
                            
                        
                        else if(number<=(2/3)){
                            console.log('computer picked paper');
                            computerMove='paper';
                            console.log('you won');
                        
                            
                            result='won'; 
                            
                        }
                        else{
                            console.log('computer picked scissors');
                            console.log('tie');
                            
                        
                            result='tie';
                            computerMove='scissors';

                            
                        }
                    }
                    if(result==='won'){
                        score.wins++;
                        console.log(score);
                    }
                    else if(result==='lose'){
                        score.loses++;
                        console.log(score);
                    }   
                    else{
                        score.tie++;
                        console.log(score);
                    }
                    localStorage.setItem('scre',JSON.stringify(score));
                    document.querySelector('.js-score').innerHTML= `wins:${score.wins},loses:${score.loses},tie ${score.tie}`;
                    document.querySelector('.js-result').innerHTML=`You ${result}`;
                    document.querySelector('.js-moves').innerHTML=`You <img src="${variable}-emoji.png" class="op-em"> Computer <img src="${computerMove}-emoji.png" class="op-em"> `;
                
            }
                
        
        
            
            
                
            
                        
        


    
            
        