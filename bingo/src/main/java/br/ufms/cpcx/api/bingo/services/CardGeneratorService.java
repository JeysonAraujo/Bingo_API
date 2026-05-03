package br.ufms.cpcx.api.bingo.services;


import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;


@Service
public class CardGeneratorService {
    private static final int FREE_SPACE = 0;

    public List<Integer> generateCardNumbers() {
        List<Integer> numbers = new ArrayList<>();

        numbers.addAll(randomNumbers(1,15));   //B
        numbers.addAll(randomNumbers(16,30));  //I

        /*
        -- NÃO FUNCIONA POR CONTA QUE O ARRAYLIST É INTEGER --
        List<Integer> colun = randomNumbers(31,45).subList(0, 4);  //N
        numbers.add(colun.get(0));
        numbers.add(colun.get(1));
        numbers.add(Integer.valueOf("FREE SPACE"));
        numbers.add(colun.get(2));
        numbers.add(colun.get(3));*/

        List<Integer> colun = randomNumbers(31,45); //N
        colun.set(2, FREE_SPACE);
        numbers.addAll(colun);

        numbers.addAll(randomNumbers(46,60));  //G
        numbers.addAll(randomNumbers(61,75));  //O
        return numbers;
    }

    private List<Integer> randomNumbers(int start, int end) {
        return new Random()
                .ints(start, end + 1)
                .distinct()
                .limit(5)
                .boxed()
                .collect(Collectors.toCollection(ArrayList::new));
    }
}
