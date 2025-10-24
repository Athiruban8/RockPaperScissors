package com.athi.rps;

import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin
public class ScoreController {
    static Score score = new Score(30,10,20);
    @GetMapping("/status")
    public String getStatus(){
        return "everything's alright";
    }
    @GetMapping("/score")
    public Score getScore(){
        return score;
    }

    @PatchMapping("/score/wins")
    public Score updateWins(@RequestParam(name = "new-val") int newVal){
        score.setWins(newVal);
        return score;
    }

    @PutMapping("/score")
    public Score newScore(@RequestBody Score newScore){
        score = newScore;
        return score;
    }
    @PostMapping("score/wins")
    public Score increaseWins(){
        score.setWins(score.getWins()+1);
        return score;
    }
    @PostMapping("score/losses")
    public Score increaseLosses(){
        score.setLosses(score.getLosses()+1);
        return score;
    }
    @PostMapping("score/draws")
    public Score increaseDraws(){
        score.setDraws(score.getDraws()+1);
        return score;
    }

    @DeleteMapping("/score")
    public void deleteScore(){
        score = null;
    }
    @GetMapping("/score/{winsLossesOrDraws}")
    public int getWinsLossesOrDraws(@PathVariable String winsLossesOrDraws){
        if(winsLossesOrDraws.equalsIgnoreCase("wins")){
            return score.getWins();
        }
        if(winsLossesOrDraws.equalsIgnoreCase("losses")){
            return score.getLosses();
        }
        return score.getDraws();
    }
//    @GetMapping("/score/wins")
//    public int getWins(){
//        return score.getWins();
//    }
//
//    @GetMapping("/score/losses")
//    public int getLosses(){
//        return score.getLosses();
//    }
//
//    @GetMapping("/score/draws")
//    public int getDraws(){
//        return score.getDraws();
//    }
}
