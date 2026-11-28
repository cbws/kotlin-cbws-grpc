package cloud.cbws.api.kubernetes.v1alpha1

import cloud.cbws.api.kubernetes.v1alpha1.KubernetesServiceGrpc.getServiceDescriptor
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
 * Holder for Kotlin coroutine-based client and server APIs for cbws.kubernetes.v1alpha1.KubernetesService.
 */
public object KubernetesServiceGrpcKt {
  public const val SERVICE_NAME: String = KubernetesServiceGrpc.SERVICE_NAME

  @JvmStatic
  public val serviceDescriptor: ServiceDescriptor
    get() = getServiceDescriptor()

  public val listClustersMethod: MethodDescriptor<ListClustersRequest, ListClustersResponse>
    @JvmStatic
    get() = KubernetesServiceGrpc.getListClustersMethod()

  public val getClusterMethod: MethodDescriptor<GetClusterRequest, Cluster>
    @JvmStatic
    get() = KubernetesServiceGrpc.getGetClusterMethod()

  public val updateClusterMethod: MethodDescriptor<UpdateClusterRequest, Operation>
    @JvmStatic
    get() = KubernetesServiceGrpc.getUpdateClusterMethod()

  public val listNodePoolsMethod: MethodDescriptor<ListNodePoolsRequest, ListNodePoolsResponse>
    @JvmStatic
    get() = KubernetesServiceGrpc.getListNodePoolsMethod()

  public val getNodePoolMethod: MethodDescriptor<GetNodePoolRequest, NodePool>
    @JvmStatic
    get() = KubernetesServiceGrpc.getGetNodePoolMethod()

  public val createNodePoolMethod: MethodDescriptor<CreateNodePoolRequest, Operation>
    @JvmStatic
    get() = KubernetesServiceGrpc.getCreateNodePoolMethod()

  public val updateNodePoolMethod: MethodDescriptor<UpdateNodePoolRequest, Operation>
    @JvmStatic
    get() = KubernetesServiceGrpc.getUpdateNodePoolMethod()

  public val deleteNodePoolMethod: MethodDescriptor<DeleteNodePoolRequest, Operation>
    @JvmStatic
    get() = KubernetesServiceGrpc.getDeleteNodePoolMethod()

  public val listNodesMethod: MethodDescriptor<ListNodesRequest, ListNodesResponse>
    @JvmStatic
    get() = KubernetesServiceGrpc.getListNodesMethod()

  public val getNodeMethod: MethodDescriptor<GetNodeRequest, Node>
    @JvmStatic
    get() = KubernetesServiceGrpc.getGetNodeMethod()

  /**
   * A stub for issuing RPCs to a(n) cbws.kubernetes.v1alpha1.KubernetesService service as suspending coroutines.
   */
  @StubFor(KubernetesServiceGrpc::class)
  public class KubernetesServiceCoroutineStub @JvmOverloads constructor(
    channel: Channel,
    callOptions: CallOptions = DEFAULT,
  ) : AbstractCoroutineStub<KubernetesServiceCoroutineStub>(channel, callOptions) {
    override fun build(channel: Channel, callOptions: CallOptions): KubernetesServiceCoroutineStub = KubernetesServiceCoroutineStub(channel, callOptions)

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
    public suspend fun listClusters(request: ListClustersRequest, headers: Metadata = Metadata()): ListClustersResponse = unaryRpc(
      channel,
      KubernetesServiceGrpc.getListClustersMethod(),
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
    public suspend fun getCluster(request: GetClusterRequest, headers: Metadata = Metadata()): Cluster = unaryRpc(
      channel,
      KubernetesServiceGrpc.getGetClusterMethod(),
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
    public suspend fun updateCluster(request: UpdateClusterRequest, headers: Metadata = Metadata()): Operation = unaryRpc(
      channel,
      KubernetesServiceGrpc.getUpdateClusterMethod(),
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
    public suspend fun listNodePools(request: ListNodePoolsRequest, headers: Metadata = Metadata()): ListNodePoolsResponse = unaryRpc(
      channel,
      KubernetesServiceGrpc.getListNodePoolsMethod(),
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
    public suspend fun getNodePool(request: GetNodePoolRequest, headers: Metadata = Metadata()): NodePool = unaryRpc(
      channel,
      KubernetesServiceGrpc.getGetNodePoolMethod(),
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
    public suspend fun createNodePool(request: CreateNodePoolRequest, headers: Metadata = Metadata()): Operation = unaryRpc(
      channel,
      KubernetesServiceGrpc.getCreateNodePoolMethod(),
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
    public suspend fun updateNodePool(request: UpdateNodePoolRequest, headers: Metadata = Metadata()): Operation = unaryRpc(
      channel,
      KubernetesServiceGrpc.getUpdateNodePoolMethod(),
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
    public suspend fun deleteNodePool(request: DeleteNodePoolRequest, headers: Metadata = Metadata()): Operation = unaryRpc(
      channel,
      KubernetesServiceGrpc.getDeleteNodePoolMethod(),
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
    public suspend fun listNodes(request: ListNodesRequest, headers: Metadata = Metadata()): ListNodesResponse = unaryRpc(
      channel,
      KubernetesServiceGrpc.getListNodesMethod(),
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
    public suspend fun getNode(request: GetNodeRequest, headers: Metadata = Metadata()): Node = unaryRpc(
      channel,
      KubernetesServiceGrpc.getGetNodeMethod(),
      request,
      callOptions,
      headers
    )
  }

  /**
   * Skeletal implementation of the cbws.kubernetes.v1alpha1.KubernetesService service based on Kotlin coroutines.
   */
  public abstract class KubernetesServiceCoroutineImplBase(
    coroutineContext: CoroutineContext = EmptyCoroutineContext,
  ) : AbstractCoroutineServerImpl(coroutineContext) {
    /**
     * Returns the response to an RPC for cbws.kubernetes.v1alpha1.KubernetesService.ListClusters.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun listClusters(request: ListClustersRequest): ListClustersResponse = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.kubernetes.v1alpha1.KubernetesService.ListClusters is unimplemented"))

    /**
     * Returns the response to an RPC for cbws.kubernetes.v1alpha1.KubernetesService.GetCluster.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun getCluster(request: GetClusterRequest): Cluster = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.kubernetes.v1alpha1.KubernetesService.GetCluster is unimplemented"))

    /**
     * Returns the response to an RPC for cbws.kubernetes.v1alpha1.KubernetesService.UpdateCluster.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun updateCluster(request: UpdateClusterRequest): Operation = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.kubernetes.v1alpha1.KubernetesService.UpdateCluster is unimplemented"))

    /**
     * Returns the response to an RPC for cbws.kubernetes.v1alpha1.KubernetesService.ListNodePools.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun listNodePools(request: ListNodePoolsRequest): ListNodePoolsResponse = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.kubernetes.v1alpha1.KubernetesService.ListNodePools is unimplemented"))

    /**
     * Returns the response to an RPC for cbws.kubernetes.v1alpha1.KubernetesService.GetNodePool.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun getNodePool(request: GetNodePoolRequest): NodePool = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.kubernetes.v1alpha1.KubernetesService.GetNodePool is unimplemented"))

    /**
     * Returns the response to an RPC for cbws.kubernetes.v1alpha1.KubernetesService.CreateNodePool.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun createNodePool(request: CreateNodePoolRequest): Operation = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.kubernetes.v1alpha1.KubernetesService.CreateNodePool is unimplemented"))

    /**
     * Returns the response to an RPC for cbws.kubernetes.v1alpha1.KubernetesService.UpdateNodePool.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun updateNodePool(request: UpdateNodePoolRequest): Operation = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.kubernetes.v1alpha1.KubernetesService.UpdateNodePool is unimplemented"))

    /**
     * Returns the response to an RPC for cbws.kubernetes.v1alpha1.KubernetesService.DeleteNodePool.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun deleteNodePool(request: DeleteNodePoolRequest): Operation = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.kubernetes.v1alpha1.KubernetesService.DeleteNodePool is unimplemented"))

    /**
     * Returns the response to an RPC for cbws.kubernetes.v1alpha1.KubernetesService.ListNodes.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun listNodes(request: ListNodesRequest): ListNodesResponse = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.kubernetes.v1alpha1.KubernetesService.ListNodes is unimplemented"))

    /**
     * Returns the response to an RPC for cbws.kubernetes.v1alpha1.KubernetesService.GetNode.
     *
     * If this method fails with a [StatusException], the RPC will fail with the corresponding
     * [io.grpc.Status].  If this method fails with a [java.util.concurrent.CancellationException], the RPC will fail
     * with status `Status.CANCELLED`.  If this method fails for any other reason, the RPC will
     * fail with `Status.UNKNOWN` with the exception as a cause.
     *
     * @param request The request from the client.
     */
    public open suspend fun getNode(request: GetNodeRequest): Node = throw StatusException(UNIMPLEMENTED.withDescription("Method cbws.kubernetes.v1alpha1.KubernetesService.GetNode is unimplemented"))

    final override fun bindService(): ServerServiceDefinition = builder(getServiceDescriptor())
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = KubernetesServiceGrpc.getListClustersMethod(),
      implementation = ::listClusters
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = KubernetesServiceGrpc.getGetClusterMethod(),
      implementation = ::getCluster
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = KubernetesServiceGrpc.getUpdateClusterMethod(),
      implementation = ::updateCluster
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = KubernetesServiceGrpc.getListNodePoolsMethod(),
      implementation = ::listNodePools
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = KubernetesServiceGrpc.getGetNodePoolMethod(),
      implementation = ::getNodePool
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = KubernetesServiceGrpc.getCreateNodePoolMethod(),
      implementation = ::createNodePool
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = KubernetesServiceGrpc.getUpdateNodePoolMethod(),
      implementation = ::updateNodePool
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = KubernetesServiceGrpc.getDeleteNodePoolMethod(),
      implementation = ::deleteNodePool
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = KubernetesServiceGrpc.getListNodesMethod(),
      implementation = ::listNodes
    ))
      .addMethod(unaryServerMethodDefinition(
      context = this.context,
      descriptor = KubernetesServiceGrpc.getGetNodeMethod(),
      implementation = ::getNode
    )).build()
  }
}
