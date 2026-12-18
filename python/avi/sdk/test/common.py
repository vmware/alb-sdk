# Copyright 2021 VMware, Inc.
# SPDX-License-Identifier: Apache License 2.0

'''
Created on Feb 10, 2016

@author: grastogi
'''

import os
import subprocess
import tempfile


def _openssl(*args, cwd):
    subprocess.run(['openssl', *args], cwd=cwd, check=True,
                   stdout=subprocess.DEVNULL, stderr=subprocess.DEVNULL)


def get_sample_ssl_params(folder_path=''):
    '''
    Generates a throwaway CA and a server certificate signed by it using the
    openssl CLI. Nothing is read from or written to disk outside a temp dir.

    folder_path is unused and kept for caller compatibility.
    Returns (server_crt, server_key, ca_key, ca_cert) as PEM strings.
    '''
    with tempfile.TemporaryDirectory() as tmp:
        _openssl('req', '-x509', '-newkey', 'rsa:2048', '-nodes', '-days', '30',
                 '-keyout', 'ca.key', '-out', 'ca.crt',
                 '-subj', '/CN=avi-sample-ca', cwd=tmp)
        _openssl('req', '-newkey', 'rsa:2048', '-nodes',
                 '-keyout', 'server.key', '-out', 'server.csr',
                 '-subj', '/CN=avi-sample-server', cwd=tmp)
        _openssl('x509', '-req', '-in', 'server.csr', '-CA', 'ca.crt',
                 '-CAkey', 'ca.key', '-CAcreateserial', '-days', '30',
                 '-out', 'server.crt', cwd=tmp)
        pems = []
        for name in ('server.crt', 'server.key', 'ca.key', 'ca.crt'):
            with open(os.path.join(tmp, name)) as f:
                pems.append(f.read())
    return tuple(pems)
