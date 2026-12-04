package cloud.cbws.api.billing.v1alpha1

import cloud.cbws.api.billing.v1alpha1.BillingAccountsServiceGrpc.getServiceDescriptor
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
 * Holder for Kotlin coroutine-based client and server APIs for cbws.billing.v1alpha1.BillingAccountsService.
 */
public object BillingAccountsServiceGrpcKt {
  public const val SERVICE_NAME: String = BillingAccountsServiceGrpc.SERVICE_NAME

  @JvmStatic
  public val serviceDescriptor: ServiceDescriptor
    get() = getServiceDescriptor()

  public val listBillingAccountsMethod:
      MethodDescriptor<ListBillingAccountsRequest, ListBillingAccountsResponse>
    @JvmStatic
    get() = BillingAccountsServiceGrpc.getListBillingAccountsMethod()

  public val getBillingAccountMethod: MethodDescriptor<GetBillingAccountRequest, BillingAccount>
    @JvmStatic
    get() = BillingAccountsServiceGrpc.getGetBillingAccountMethod()

  public val createBillingAccountMethod: MethodDescriptor<CreateBillingAccountRequest, Operation>
    @JvmStatic
    get() = BillingAccountsServiceGrpc.getCreateBillingAccountMethod()

  public val updateBillingAccountMethod: MethodDescriptor<UpdateBillingAccountRequest, Operation>
    @JvmStatic
    get() = BillingAccountsServiceGrpc.getUpdateBillingAccountMethod()

  public val deleteBillingAccountMethod: MethodDescriptor<DeleteBillingAccountRequest, Operation>
    @JvmStatic
    get() = BillingAccountsServiceGrpc.getDeleteBillingAccountMethod()

  /**
   * A stub for issuing RPCs to a(n) cbws.billing.v1alpha1.BillingAccountsService service as suspending coroutines.
   */
  @StubFor(BillingAccountsServiceGrpc::class)
  public class BillingAccountsServiceCoroutineStub @JvmOverloads constructor(
    channel: Channel,
    callOptions: CallOptions = DEFAULT,
  ) : AbstractCoroutineStub<BillingAccountsServiceCoroutineStub>(channel, callOptions) {
    override fun build(channel: Channel, callOptions: CallOptions): BillingAccountsServiceCoroutineStub = BillingAccountsServiceCoroutineStub(channel, callOptions)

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
    public suspend fun listBillingAccounts(request: ListBillingAccountsRequest, headers: Metadata = Metadata()): ListBillingAccountsResponse = unaryRpc(
      channel,
      BillingAccountsServiceGrpc.getListBillingAccountsMethod(),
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
    public suspend fun getBillingAccount(request: GetBillingAccountRequest, headers: Metadata = Metadata()): BillingAccount = unaryRpc(
      channel,
      BillingAccountsServiceGrpc.getGetBillingAccountMethod(),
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
    public suspend fun createBillingAccount(request: CreateBillingAccountRequest, headers: Metadata = Metadata()): Operation = unaryRpc(
      channel,
      BillingAccountsServiceGrpc.getCreateBillingAccountMethod(),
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
    public suspend fun updateBillingAccount(request: UpdateBillingAccountRequest, headers: Metadata = Metadata()): Operation = unaryRpc(
      channel,
      BillingAccountsServiceGrpc.getUpdateBillingAccountMethod(),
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
    public suspend fun deleteBillingAccount(request: DeleteBillingAccountRequest, headers: Metadata = Metadata()): Operation = unaryRpc(
      channel,
      BillingAccountsServiceGrpc.getDeleteBillingAccountMethod(),
      request,
      callOptions,
      headers
    )
  }

  /**
   * Skeletal implementation of the cbws.billing.v1alpha1.BillingAccountsService service based on Kotlin coroutines.
   */
  public abstract class BillingAccountsServiceCoroutineImplBase(
    coroutineContext: CoroutineContext = EmptyCoroutineContext,
  ) : AbstractCoroutineServerImpl(coroutineContext) {
    /**
     * Returns the response to an RPC for cbws.billing.v1alpha1.BillingAccountsService.ListBillingAccounts.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun listBillingAccounts(request: ListBillingAccountsRequest): ListBillingAccountsResponse = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.billing.v1alpha1.BillingAccountsService.ListBillingAccounts is unimplemented"))

    /**
     * Returns the response to an RPC for cbws.billing.v1alpha1.BillingAccountsService.GetBillingAccount.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun getBillingAccount(request: GetBillingAccountRequest): BillingAccount = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.billing.v1alpha1.BillingAccountsService.GetBillingAccount is unimplemented"))

    /**
     * Returns the response to an RPC for cbws.billing.v1alpha1.BillingAccountsService.CreateBillingAccount.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun createBillingAccount(request: CreateBillingAccountRequest): Operation = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.billing.v1alpha1.BillingAccountsService.CreateBillingAccount is unimplemented"))

    /**
     * Returns the response to an RPC for cbws.billing.v1alpha1.BillingAccountsService.UpdateBillingAccount.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun updateBillingAccount(request: UpdateBillingAccountRequest): Operation = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.billing.v1alpha1.BillingAccountsService.UpdateBillingAccount is unimplemented"))

    /**
     * Returns the response to an RPC for cbws.billing.v1alpha1.BillingAccountsService.DeleteBillingAccount.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun deleteBillingAccount(request: DeleteBillingAccountRequest): Operation = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.billing.v1alpha1.BillingAccountsService.DeleteBillingAccount is unimplemented"))

    final override fun bindService(): ServerServiceDefinition = builder(getServiceDescriptor())
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = BillingAccountsServiceGrpc.getListBillingAccountsMethod(),
      implementation = ::listBillingAccounts
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = BillingAccountsServiceGrpc.getGetBillingAccountMethod(),
      implementation = ::getBillingAccount
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = BillingAccountsServiceGrpc.getCreateBillingAccountMethod(),
      implementation = ::createBillingAccount
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = BillingAccountsServiceGrpc.getUpdateBillingAccountMethod(),
      implementation = ::updateBillingAccount
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = BillingAccountsServiceGrpc.getDeleteBillingAccountMethod(),
      implementation = ::deleteBillingAccount
    )).build()
  }
}
