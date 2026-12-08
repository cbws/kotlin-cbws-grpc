package cloud.cbws.api.service_management.service_control.v1alpha1

import cloud.cbws.api.service_management.service_control.v1alpha1.ServiceControlServiceGrpc.getServiceDescriptor
import io.grpc.CallOptions
import io.grpc.CallOptions.DEFAULT
import io.grpc.Channel
import io.grpc.Metadata
import io.grpc.MethodDescriptor
import io.grpc.ServerServiceDefinition
import io.grpc.ServerServiceDefinition.builder
import io.grpc.ServiceDescriptor
import io.grpc.Status.UNIMPLEMENTED
import io.grpc.StatusException
import io.grpc.kotlin.AbstractCoroutineServerImpl
import io.grpc.kotlin.AbstractCoroutineStub
import io.grpc.kotlin.ClientCalls.unaryRpc
import io.grpc.kotlin.ServerCalls.unaryServerMethodDefinition
import io.grpc.kotlin.StubFor
import kotlin.String
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.EmptyCoroutineContext
import kotlin.jvm.JvmOverloads
import kotlin.jvm.JvmStatic

/**
 * Holder for Kotlin coroutine-based client and server APIs for cbws.service_management.service_control.v1alpha1.ServiceControlService.
 */
public object ServiceControlServiceGrpcKt {
  public const val SERVICE_NAME: String = ServiceControlServiceGrpc.SERVICE_NAME

  @JvmStatic
  public val serviceDescriptor: ServiceDescriptor
    get() = getServiceDescriptor()

  public val checkOperationMethod: MethodDescriptor<CheckOperationRequest, CheckOperationResponse>
    @JvmStatic
    get() = ServiceControlServiceGrpc.getCheckOperationMethod()

  public val reportOperationMethod:
      MethodDescriptor<ReportOperationRequest, ReportOperationResponse>
    @JvmStatic
    get() = ServiceControlServiceGrpc.getReportOperationMethod()

  public val allocateOperationMethod:
      MethodDescriptor<AllocateOperationRequest, AllocateOperationResponse>
    @JvmStatic
    get() = ServiceControlServiceGrpc.getAllocateOperationMethod()

  public val generateAccessTokenMethod:
      MethodDescriptor<GenerateAccessTokenRequest, GenerateAccessTokenResponse>
    @JvmStatic
    get() = ServiceControlServiceGrpc.getGenerateAccessTokenMethod()

  public val generateIdTokenMethod:
      MethodDescriptor<GenerateIdTokenRequest, GenerateIdTokenResponse>
    @JvmStatic
    get() = ServiceControlServiceGrpc.getGenerateIdTokenMethod()

  public val signJwtMethod: MethodDescriptor<SignJwtRequest, SignJwtResponse>
    @JvmStatic
    get() = ServiceControlServiceGrpc.getSignJwtMethod()

  public val signBlobMethod: MethodDescriptor<SignBlobRequest, SignBlobResponse>
    @JvmStatic
    get() = ServiceControlServiceGrpc.getSignBlobMethod()

  /**
   * A stub for issuing RPCs to a(n) cbws.service_management.service_control.v1alpha1.ServiceControlService service as suspending coroutines.
   */
  @StubFor(ServiceControlServiceGrpc::class)
  public class ServiceControlServiceCoroutineStub @JvmOverloads constructor(
    channel: Channel,
    callOptions: CallOptions = DEFAULT,
  ) : AbstractCoroutineStub<ServiceControlServiceCoroutineStub>(channel, callOptions) {
    override fun build(channel: Channel, callOptions: CallOptions): ServiceControlServiceCoroutineStub = ServiceControlServiceCoroutineStub(channel, callOptions)

    /**
     * Executes this RPC and returns the response message, suspending until the RPC completes
     * with [`Status.OK`][io.grpc.Status].  If the RPC completes with another status, a corresponding
     * [StatusException] is thrown.  If this coroutine is cancelled, the RPC is also cancelled
     * with the corresponding exception as a cause.
     *
     * @param request The request message to send to the server.
     *
     * @param headers Metadata to attach to the request.  Most users will not need this.
     *
     * @return The single response from the server.
     */
    public suspend fun checkOperation(request: CheckOperationRequest, headers: Metadata = Metadata()): CheckOperationResponse = unaryRpc(
      channel,
      ServiceControlServiceGrpc.getCheckOperationMethod(),
      request,
      callOptions,
      headers
    )

    /**
     * Executes this RPC and returns the response message, suspending until the RPC completes
     * with [`Status.OK`][io.grpc.Status].  If the RPC completes with another status, a corresponding
     * [StatusException] is thrown.  If this coroutine is cancelled, the RPC is also cancelled
     * with the corresponding exception as a cause.
     *
     * @param request The request message to send to the server.
     *
     * @param headers Metadata to attach to the request.  Most users will not need this.
     *
     * @return The single response from the server.
     */
    public suspend fun reportOperation(request: ReportOperationRequest, headers: Metadata = Metadata()): ReportOperationResponse = unaryRpc(
      channel,
      ServiceControlServiceGrpc.getReportOperationMethod(),
      request,
      callOptions,
      headers
    )

    /**
     * Executes this RPC and returns the response message, suspending until the RPC completes
     * with [`Status.OK`][io.grpc.Status].  If the RPC completes with another status, a corresponding
     * [StatusException] is thrown.  If this coroutine is cancelled, the RPC is also cancelled
     * with the corresponding exception as a cause.
     *
     * @param request The request message to send to the server.
     *
     * @param headers Metadata to attach to the request.  Most users will not need this.
     *
     * @return The single response from the server.
     */
    public suspend fun allocateOperation(request: AllocateOperationRequest, headers: Metadata = Metadata()): AllocateOperationResponse = unaryRpc(
      channel,
      ServiceControlServiceGrpc.getAllocateOperationMethod(),
      request,
      callOptions,
      headers
    )

    /**
     * Executes this RPC and returns the response message, suspending until the RPC completes
     * with [`Status.OK`][io.grpc.Status].  If the RPC completes with another status, a corresponding
     * [StatusException] is thrown.  If this coroutine is cancelled, the RPC is also cancelled
     * with the corresponding exception as a cause.
     *
     * @param request The request message to send to the server.
     *
     * @param headers Metadata to attach to the request.  Most users will not need this.
     *
     * @return The single response from the server.
     */
    public suspend fun generateAccessToken(request: GenerateAccessTokenRequest, headers: Metadata = Metadata()): GenerateAccessTokenResponse = unaryRpc(
      channel,
      ServiceControlServiceGrpc.getGenerateAccessTokenMethod(),
      request,
      callOptions,
      headers
    )

    /**
     * Executes this RPC and returns the response message, suspending until the RPC completes
     * with [`Status.OK`][io.grpc.Status].  If the RPC completes with another status, a corresponding
     * [StatusException] is thrown.  If this coroutine is cancelled, the RPC is also cancelled
     * with the corresponding exception as a cause.
     *
     * @param request The request message to send to the server.
     *
     * @param headers Metadata to attach to the request.  Most users will not need this.
     *
     * @return The single response from the server.
     */
    public suspend fun generateIdToken(request: GenerateIdTokenRequest, headers: Metadata = Metadata()): GenerateIdTokenResponse = unaryRpc(
      channel,
      ServiceControlServiceGrpc.getGenerateIdTokenMethod(),
      request,
      callOptions,
      headers
    )

    /**
     * Executes this RPC and returns the response message, suspending until the RPC completes
     * with [`Status.OK`][io.grpc.Status].  If the RPC completes with another status, a corresponding
     * [StatusException] is thrown.  If this coroutine is cancelled, the RPC is also cancelled
     * with the corresponding exception as a cause.
     *
     * @param request The request message to send to the server.
     *
     * @param headers Metadata to attach to the request.  Most users will not need this.
     *
     * @return The single response from the server.
     */
    public suspend fun signJwt(request: SignJwtRequest, headers: Metadata = Metadata()): SignJwtResponse = unaryRpc(
      channel,
      ServiceControlServiceGrpc.getSignJwtMethod(),
      request,
      callOptions,
      headers
    )

    /**
     * Executes this RPC and returns the response message, suspending until the RPC completes
     * with [`Status.OK`][io.grpc.Status].  If the RPC completes with another status, a corresponding
     * [StatusException] is thrown.  If this coroutine is cancelled, the RPC is also cancelled
     * with the corresponding exception as a cause.
     *
     * @param request The request message to send to the server.
     *
     * @param headers Metadata to attach to the request.  Most users will not need this.
     *
     * @return The single response from the server.
     */
    public suspend fun signBlob(request: SignBlobRequest, headers: Metadata = Metadata()): SignBlobResponse = unaryRpc(
      channel,
      ServiceControlServiceGrpc.getSignBlobMethod(),
      request,
      callOptions,
      headers
    )
  }

  /**
   * Skeletal implementation of the cbws.service_management.service_control.v1alpha1.ServiceControlService service based on Kotlin coroutines.
   */
  public abstract class ServiceControlServiceCoroutineImplBase(
    coroutineContext: CoroutineContext = EmptyCoroutineContext,
  ) : AbstractCoroutineServerImpl(coroutineContext) {
    /**
     * Returns the response to an RPC for cbws.service_management.service_control.v1alpha1.ServiceControlService.CheckOperation.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun checkOperation(request: CheckOperationRequest): CheckOperationResponse = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.service_management.service_control.v1alpha1.ServiceControlService.CheckOperation is unimplemented"))

    /**
     * Returns the response to an RPC for cbws.service_management.service_control.v1alpha1.ServiceControlService.ReportOperation.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun reportOperation(request: ReportOperationRequest): ReportOperationResponse = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.service_management.service_control.v1alpha1.ServiceControlService.ReportOperation is unimplemented"))

    /**
     * Returns the response to an RPC for cbws.service_management.service_control.v1alpha1.ServiceControlService.AllocateOperation.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun allocateOperation(request: AllocateOperationRequest): AllocateOperationResponse = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.service_management.service_control.v1alpha1.ServiceControlService.AllocateOperation is unimplemented"))

    /**
     * Returns the response to an RPC for cbws.service_management.service_control.v1alpha1.ServiceControlService.GenerateAccessToken.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun generateAccessToken(request: GenerateAccessTokenRequest): GenerateAccessTokenResponse = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.service_management.service_control.v1alpha1.ServiceControlService.GenerateAccessToken is unimplemented"))

    /**
     * Returns the response to an RPC for cbws.service_management.service_control.v1alpha1.ServiceControlService.GenerateIdToken.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun generateIdToken(request: GenerateIdTokenRequest): GenerateIdTokenResponse = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.service_management.service_control.v1alpha1.ServiceControlService.GenerateIdToken is unimplemented"))

    /**
     * Returns the response to an RPC for cbws.service_management.service_control.v1alpha1.ServiceControlService.SignJwt.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun signJwt(request: SignJwtRequest): SignJwtResponse = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.service_management.service_control.v1alpha1.ServiceControlService.SignJwt is unimplemented"))

    /**
     * Returns the response to an RPC for cbws.service_management.service_control.v1alpha1.ServiceControlService.SignBlob.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun signBlob(request: SignBlobRequest): SignBlobResponse = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.service_management.service_control.v1alpha1.ServiceControlService.SignBlob is unimplemented"))

    final override fun bindService(): ServerServiceDefinition = builder(getServiceDescriptor())
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = ServiceControlServiceGrpc.getCheckOperationMethod(),
      implementation = ::checkOperation
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = ServiceControlServiceGrpc.getReportOperationMethod(),
      implementation = ::reportOperation
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = ServiceControlServiceGrpc.getAllocateOperationMethod(),
      implementation = ::allocateOperation
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = ServiceControlServiceGrpc.getGenerateAccessTokenMethod(),
      implementation = ::generateAccessToken
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = ServiceControlServiceGrpc.getGenerateIdTokenMethod(),
      implementation = ::generateIdToken
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = ServiceControlServiceGrpc.getSignJwtMethod(),
      implementation = ::signJwt
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = ServiceControlServiceGrpc.getSignBlobMethod(),
      implementation = ::signBlob
    )).build()
  }
}
