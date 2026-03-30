package ApiInvocation;

public enum InvocationStatus {
    PICKED,            // template tiré + tampon créé
    MONSTER_CREATED,   // monsterId reçu
    PLAYER_UPDATED,    // joueur a stocké monsterId
    COMPLETED,
    ERROR
}
