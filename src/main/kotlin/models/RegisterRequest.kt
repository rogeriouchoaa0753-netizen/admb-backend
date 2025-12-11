package admb.models

import kotlinx.serialization.Serializable

@Serializable
data class RegisterRequest(
    val nome: String,
    val sobrenome: String? = null,
    val email: String,
    val password: String,
    val dataNascimento: Long? = null,
    val cpf: String? = null,
    val telefone: String? = null,
    val cep: String? = null,
    val endereco: String? = null,
    val estadoCivil: String? = null,
    val fotoPerfil: String? = null,
    val ocupacaoId: Int? = null,
    val igrejaId: Int? = null,
    val departamentoId: Int? = null,
    val dataCasamento: Long? = null,
    val conjugueNome: String? = null
)