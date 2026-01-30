package iscteiul.ista.battleship;

/**
 * Representa um navio do tipo Galeão no jogo.
 * <p>
 * Um Galeão ocupa um total de {@value #SIZE} posições e tem uma forma geométrica
 * específica dependendo da sua orientação.
 */
public class Galleon extends Ship {

    /**
     * O tamanho fixo do Galeão (número de células ocupadas).
     */
    private static final Integer SIZE = 5;

    /**
     * O nome identificador deste tipo de navio.
     */
    private static final String NAME = "Galeao";

    /**
     * Constrói uma nova instância de um Galeão.
     * * @param bearing A orientação cardeal do navio (Norte, Sul, Este, Oeste).
     * Este valor é passado para a superclasse e corresponde ao atributo {@link Ship#bearing}.
     * @param pos     A posição inicial de referência (proa) no grelha.
     * Este valor é passado para a superclasse e corresponde ao atributo {@link Ship#pos}.
     * @throws IllegalArgumentException Se a orientação (bearing) for nula ou inválida.
     */
    public Galleon(Compass bearing, IPosition pos) throws IllegalArgumentException {
        // Passa o NOME estático, e os argumentos recebidos para a superclasse Ship
        super(Galleon.NAME, bearing, pos);

        if (bearing == null)
            throw new NullPointerException("ERROR! invalid bearing for the galleon");

        // Define a forma do navio com base na orientação
        switch (bearing) {
            case NORTH:
                fillNorth(pos);
                break;
            case EAST:
                fillEast(pos);
                break;
            case SOUTH:
                fillSouth(pos);
                break;
            case WEST:
                fillWest(pos);
                break;

            default:
                throw new IllegalArgumentException("ERROR! invalid bearing for the galleon");
        }
    }

    /**
     * Obtém o tamanho total do navio.
     * * @return O número de posições ocupadas, que é sempre {@value #SIZE} para o Galeão.
     * @see battleship.Ship#getSize()
     */
    @Override
    public Integer getSize() {
        return Galleon.SIZE;
    }

    /**
     * Preenche as posições do navio quando orientado para Norte.
     * @param pos A posição de referência.
     */
    private void fillNorth(IPosition pos) {
        for (int i = 0; i < 3; i++) {
            getPositions().add(new Position(pos.getRow(), pos.getColumn() + i));
        }
        getPositions().add(new Position(pos.getRow() + 1, pos.getColumn() + 1));
        getPositions().add(new Position(pos.getRow() + 2, pos.getColumn() + 1));
    }

    /**
     * Preenche as posições do navio quando orientado para Sul.
     * @param pos A posição de referência.
     */
    private void fillSouth(IPosition pos) {
        for (int i = 0; i < 2; i++) {
            getPositions().add(new Position(pos.getRow() + i, pos.getColumn()));
        }
        for (int j = 2; j < 5; j++) {
            getPositions().add(new Position(pos.getRow() + 2, pos.getColumn() + j - 3));
        }
    }

    /**
     * Preenche as posições do navio quando orientado para Este.
     * @param pos A posição de referência.
     */
    private void fillEast(IPosition pos) {
        getPositions().add(new Position(pos.getRow(), pos.getColumn()));
        for (int i = 1; i < 4; i++) {
            getPositions().add(new Position(pos.getRow() + 1, pos.getColumn() + i - 3));
        }
        getPositions().add(new Position(pos.getRow() + 2, pos.getColumn()));
    }

    /**
     * Preenche as posições do navio quando orientado para Oeste.
     * @param pos A posição de referência.
     */
    private void fillWest(IPosition pos) {
        getPositions().add(new Position(pos.getRow(), pos.getColumn()));
        for (int i = 1; i < 4; i++) {
            getPositions().add(new Position(pos.getRow() + 1, pos.getColumn() + i - 1));
        }
        getPositions().add(new Position(pos.getRow() + 2, pos.getColumn()));
    }

    /**
     * Obtém o nome do tipo de navio.
     * * @return O nome "Galeao".
     */
    @Override
    public String getName() {
        return NAME;
    }
}