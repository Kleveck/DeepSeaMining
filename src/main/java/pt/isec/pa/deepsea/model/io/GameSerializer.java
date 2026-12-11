package pt.isec.pa.deepsea.model.io;

import pt.isec.pa.deepsea.model.data.game.Game;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/**
 * Classe utilitária responsável pela serialização e desserialização do jogo.
 *
 * Permite guardar o estado atual do jogo num ficheiro e restaurá-lo posteriormente.
 */
public class GameSerializer {

    /**
     * Guarda o estado do jogo num ficheiro.
     *
     * @param game instância do jogo a guardar
     * @param filename nome do ficheiro de destino
     * @throws RuntimeException caso ocorra erro durante a escrita
     */
    public static void save(Game game, String filename){
        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))){
            oos.writeObject(game);
        } catch(Exception e){
            throw new RuntimeException("Error saving game", e);
        }
    }

    /**
     * Carrega o estado do jogo a partir de um ficheiro.
     *
     * @param filename nome do ficheiro a ler
     * @return instância do jogo restaurada
     * @throws RuntimeException caso ocorra erro durante a leitura
     */
    public static Game load(String filename){

        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))){
            return (Game) ois.readObject();
        }  catch(Exception e){
            System.err.println("Erro ao carregar jogo: " + e.getMessage());
            return null;
        }
    }
}
