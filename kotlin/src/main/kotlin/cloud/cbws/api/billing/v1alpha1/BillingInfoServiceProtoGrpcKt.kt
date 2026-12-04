package cloud.cbws.api.billing.v1alpha1

import cloud.cbws.api.billing.v1alpha1.BillingInfoServiceGrpc.getServiceDescriptor
import com.google.longrunning.Operation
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
 * Holder for Kotlin coroutine-based client and server APIs for cbws.billing.v1alpha1.BillingInfoService.
 */
public object BillingInfoServiceGrpcKt {
  public const val SERVICE_NAME: String = BillingInfoServiceGrpc.SERVICE_NAME

  @JvmStatic
  public val serviceDescriptor: ServiceDescriptor
    get() = getServiceDescriptor()

  public val getBillingInfoMethod: MethodDescriptor<GetBillingInfoRequest, BillingInfo>
    @JvmStatic
    get() = BillingInfoServiceGrpc.getGetBillingInfoMethod()

  public val updateBillingInfoMethod: MethodDescriptor<UpdateBillingInfoRequest, Operation>
    @JvmStatic
    get() = BillingInfoServiceGrpc.getUpdateBillingInfoMethod()

  public val deleteBillingInfoMethod: MethodDescriptor<DeleteBillingInfoRequest, Operation>
    @JvmStatic
    get() = BillingInfoServiceGrpc.getDeleteBillingInfoMethod()

  public val resolveBillingInfoMethod:
      MethodDescriptor<ResolveBillingInfoRequest, ResolveBillingInfoResponse>
    @JvmStatic
    get() = BillingInfoServiceGrpc.getResolveBillingInfoMethod()

  /**
   * A stub for issuing RPCs to a(n) cbws.billing.v1alpha1.BillingInfoService service as suspending coroutines.
   */
  @StubFor(BillingInfoServiceGrpc::class)
  public class BillingInfoServiceCoroutineStub @JvmOverloads constructor(
    channel: Channel,
    callOptions: CallOptions = DEFAULT,
  ) : AbstractCoroutineStub<BillingInfoServiceCoroutineStub>(channel, callOptions) {
    override fun build(channel: Channel, callOptions: CallOptions): BillingInfoServiceCoroutineStub = BillingInfoServiceCoroutineStub(channel, callOptions)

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
    public suspend fun getBillingInfo(request: GetBillingInfoRequest, headers: Metadata = Metadata()): BillingInfo = unaryRpc(
      channel,
      BillingInfoServiceGrpc.getGetBillingInfoMethod(),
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
    public suspend fun updateBillingInfo(request: UpdateBillingInfoRequest, headers: Metadata = Metadata()): Operation = unaryRpc(
      channel,
      BillingInfoServiceGrpc.getUpdateBillingInfoMethod(),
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
    public suspend fun deleteBillingInfo(request: DeleteBillingInfoRequest, headers: Metadata = Metadata()): Operation = unaryRpc(
      channel,
      BillingInfoServiceGrpc.getDeleteBillingInfoMethod(),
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
    public suspend fun resolveBillingInfo(request: ResolveBillingInfoRequest, headers: Metadata = Metadata()): ResolveBillingInfoResponse = unaryRpc(
      channel,
      BillingInfoServiceGrpc.getResolveBillingInfoMethod(),
      request,
      callOptions,
      headers
    )
  }

  /**
   * Skeletal implementation of the cbws.billing.v1alpha1.BillingInfoService service based on Kotlin coroutines.
   */
  public abstract class BillingInfoServiceCoroutineImplBase(
    coroutineContext: CoroutineContext = EmptyCoroutineContext,
  ) : AbstractCoroutineServerImpl(coroutineContext) {
    /**
     * Returns the response to an RPC for cbws.billing.v1alpha1.BillingInfoService.GetBillingInfo.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun getBillingInfo(request: GetBillingInfoRequest): BillingInfo = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.billing.v1alpha1.BillingInfoService.GetBillingInfo is unimplemented"))

    /**
     * Returns the response to an RPC for cbws.billing.v1alpha1.BillingInfoService.UpdateBillingInfo.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun updateBillingInfo(request: UpdateBillingInfoRequest): Operation = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.billing.v1alpha1.BillingInfoService.UpdateBillingInfo is unimplemented"))

    /**
     * Returns the response to an RPC for cbws.billing.v1alpha1.BillingInfoService.DeleteBillingInfo.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun deleteBillingInfo(request: DeleteBillingInfoRequest): Operation = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.billing.v1alpha1.BillingInfoService.DeleteBillingInfo is unimplemented"))

    /**
     * Returns the response to an RPC for cbws.billing.v1alpha1.BillingInfoService.ResolveBillingInfo.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun resolveBillingInfo(request: ResolveBillingInfoRequest): ResolveBillingInfoResponse = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.billing.v1alpha1.BillingInfoService.ResolveBillingInfo is unimplemented"))

    final override fun bindService(): ServerServiceDefinition = builder(getServiceDescriptor())
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = BillingInfoServiceGrpc.getGetBillingInfoMethod(),
      implementation = ::getBillingInfo
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = BillingInfoServiceGrpc.getUpdateBillingInfoMethod(),
      implementation = ::updateBillingInfo
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = BillingInfoServiceGrpc.getDeleteBillingInfoMethod(),
      implementation = ::deleteBillingInfo
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = BillingInfoServiceGrpc.getResolveBillingInfoMethod(),
      implementation = ::resolveBillingInfo
    )).build()
  }
}
