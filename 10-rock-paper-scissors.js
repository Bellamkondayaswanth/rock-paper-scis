

        
        const score=JSON.parse(localStorage.getItem('scre'))||{wins:0,
            loses:0,
            tie:0
        };
        
            
        let computerMove;
        let number;
        let result;
        function playgame(variable1){
               
                number=Math.random();
                if(variable1==='rock'){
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
                else if(variable1==='paper'){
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
                document.querySelector('.js-moves').innerHTML=`You <img src="${variable1}-emoji.png" class="op-em"> Computer <img src="${computerMove}-emoji.png" class="op-em"> `;
               
        }
            
      
       
        
        
            
        
                    
    


