package hero.domain.name;

import hero.domain.HeroRepository;
import hero.domain.exceptions.InvalidNameFormatException;
import hero.domain.exceptions.InvalidNameLengthException;
import hero.domain.exceptions.NameAlreadyTakenException;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Name {

    private String name;

    public Name(String name, HeroRepository repository) {

        name = name.trim();

        if (name.length() < 2 || name.length() > 30) {
            throw new InvalidNameLengthException();
        }

        if (!isValidName(name)) {
            throw new InvalidNameFormatException();
        }

        if (repository.isNameTaken(name)) {
            throw new NameAlreadyTakenException(name);
        }

        this.name = name;
    }

    public Name(String name) {
        this.name = name;
    }

    private boolean isValidName(String name) {
        Pattern pattern = Pattern.compile("^[a-zA-Z\\s]+$");
        Matcher matcher = pattern.matcher(name);
        return matcher.matches();
    }

}
