package admb.routes

import admb.models.LoginRequest
import admb.models.LoginResponse
import admb.models.RegisterRequest
import admb.models.UserResponse
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import java.util.*

fun Route.authRoutes() {
    route("/api/auth") {
        // Endpoint de Login
        post("/login") {
            try {
                val request = call.receive<LoginRequest>()
                
                // TODO: Validar credenciais no banco de dados
                // Por enquanto, vamos simular um login bem-sucedido
                
                // Simulação: se email e senha não estiverem vazios, aceita
                if (request.email.isNotBlank() && request.password.isNotBlank()) {
                    // Gerar token simples (em produção, use JWT real)
                    val token = "token_${UUID.randomUUID()}"
                    
                    // Criar resposta de usuário (simulado)
                    val user = UserResponse(
                        id = 1,
                        nome = "Usuário",
                        email = request.email,
                        createdAt = System.currentTimeMillis(),
                        updatedAt = System.currentTimeMillis()
                    )
                    
                    call.respond(
                        HttpStatusCode.OK,
                        LoginResponse(
                            success = true,
                            message = "Login realizado com sucesso",
                            token = token,
                            user = user
                        )
                    )
                } else {
                    call.respond(
                        HttpStatusCode.Unauthorized,
                        LoginResponse(
                            success = false,
                            message = "Email ou senha incorretos"
                        )
                    )
                }
            } catch (e: Exception) {
                call.respond(
                    HttpStatusCode.BadRequest,
                    LoginResponse(
                        success = false,
                        message = "Erro ao processar login: ${e.message}"
                    )
                )
            }
        }
        
        // Endpoint de Registro
        post("/register") {
            try {
                val request = call.receive<RegisterRequest>()
                
                // TODO: Validar se email já existe no banco de dados
                // TODO: Criar usuário no banco de dados
                // Por enquanto, vamos simular um registro bem-sucedido
                
                // Simulação: se email não estiver vazio, aceita
                if (request.email.isNotBlank() && request.password.isNotBlank()) {
                    // Gerar token simples (em produção, use JWT real)
                    val token = "token_${UUID.randomUUID()}"
                    
                    // Criar resposta de usuário
                    val user = UserResponse(
                        id = 2, // Em produção, usar ID do banco
                        nome = request.nome,
                        sobrenome = request.sobrenome,
                        email = request.email,
                        cpf = request.cpf,
                        telefone = request.telefone,
                        cep = request.cep,
                        endereco = request.endereco,
                        estadoCivil = request.estadoCivil,
                        nomeConjuge = request.conjugueNome,
                        dataNascimento = request.dataNascimento,
                        dataSacamento = request.dataCasamento,
                        fotoPerfil = request.fotoPerfil,
                        ocupacaoId = request.ocupacaoId,
                        igrejaId = request.igrejaId,
                        departamentoId = request.departamentoId,
                        createdAt = System.currentTimeMillis(),
                        updatedAt = System.currentTimeMillis()
                    )
                    
                    call.respond(
                        HttpStatusCode.Created,
                        LoginResponse(
                            success = true,
                            message = "Usuário registrado com sucesso",
                            token = token,
                            user = user
                        )
                    )
                } else {
                    call.respond(
                        HttpStatusCode.BadRequest,
                        LoginResponse(
                            success = false,
                            message = "Email e senha são obrigatórios"
                        )
                    )
                }
            } catch (e: Exception) {
                call.respond(
                    HttpStatusCode.BadRequest,
                    LoginResponse(
                        success = false,
                        message = "Erro ao processar registro: ${e.message}"
                    )
                )
            }
        }
    }
}

